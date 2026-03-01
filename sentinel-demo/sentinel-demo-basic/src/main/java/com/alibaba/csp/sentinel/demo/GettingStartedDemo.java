/*
 * Copyright 1999-2018 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.csp.sentinel.demo;

import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.Tracer;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRule;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRuleManager;
import com.alibaba.csp.sentinel.slots.block.degrade.circuitbreaker.CircuitBreakerStrategy;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;

import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Sentinel Java 入门示例 / Sentinel Getting Started Demo
 *
 * <p>本示例演示 Sentinel 的两个核心能力：
 * <ol>
 *   <li>流量控制（Flow Control）：限制资源每秒最多通过的请求数（QPS）</li>
 *   <li>熔断降级（Circuit Breaking）：当慢调用比例过高时自动熔断，保护下游服务</li>
 * </ol>
 *
 * <p>This demo shows two core Sentinel features:
 * <ol>
 *   <li>Flow Control – cap the maximum QPS for a resource</li>
 *   <li>Circuit Breaking – open the circuit when the slow-call ratio exceeds threshold</li>
 * </ol>
 *
 * <p>运行步骤 / How to run:
 * <pre>
 *   mvn -pl sentinel-demo/sentinel-demo-basic -am -DskipTests package
 *   java -cp sentinel-demo/sentinel-demo-basic/target/classes:\
 *            ~/.m2/repository/com/alibaba/csp/sentinel-core/1.8.4/sentinel-core-1.8.4.jar \
 *        com.alibaba.csp.sentinel.demo.GettingStartedDemo
 * </pre>
 */
public class GettingStartedDemo {

    // -----------------------------------------------------------------------
    // 资源名称 / Resource names
    // -----------------------------------------------------------------------

    /** 受流量控制保护的资源 / Resource protected by flow control */
    private static final String FLOW_RESOURCE = "sayHello";

    /** 受熔断降级保护的资源 / Resource protected by circuit breaker */
    private static final String DEGRADE_RESOURCE = "remoteCall";

    // -----------------------------------------------------------------------
    // 统计计数器（线程安全）/ Thread-safe statistics counters
    // -----------------------------------------------------------------------
    private static final AtomicInteger flowPass  = new AtomicInteger();
    private static final AtomicInteger flowBlock = new AtomicInteger();
    private static final AtomicInteger degradePass  = new AtomicInteger();
    private static final AtomicInteger degradeBlock = new AtomicInteger();

    // -----------------------------------------------------------------------
    // 主入口 / Entry point
    // -----------------------------------------------------------------------

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Sentinel Java 入门示例 / Getting Started Demo ===\n");

        // 步骤 1：加载规则 / Step 1: load rules
        initFlowRule();
        initDegradeRule();

        // 步骤 2：演示流量控制 / Step 2: demonstrate flow control
        System.out.println("--- Part 1: 流量控制 (Flow Control) ---");
        System.out.println("规则：每秒最多放行 5 个请求 (Rule: max 5 QPS)\n");
        demonstrateFlowControl();

        TimeUnit.SECONDS.sleep(2);

        // 步骤 3：演示熔断降级 / Step 3: demonstrate circuit breaking
        System.out.println("\n--- Part 2: 熔断降级 (Circuit Breaking) ---");
        System.out.println("规则：慢调用（>100 ms）比例 > 60% 时熔断 10 秒");
        System.out.println("Rule: circuit opens when slow-call (>100 ms) ratio > 60% within 5 s\n");
        demonstrateCircuitBreaker();

        System.out.println("\n=== Demo 结束 / Demo finished ===");
    }

    // -----------------------------------------------------------------------
    // 规则初始化 / Rule initialization
    // -----------------------------------------------------------------------

    /**
     * 初始化流量控制规则：对 FLOW_RESOURCE 资源限制 QPS 为 5。
     * Initialize flow-control rule: limit FLOW_RESOURCE to 5 QPS.
     */
    private static void initFlowRule() {
        FlowRule rule = new FlowRule();
        rule.setResource(FLOW_RESOURCE);
        rule.setGrade(RuleConstant.FLOW_GRADE_QPS);
        rule.setCount(5);           // 每秒最多通过 5 个请求 / max 5 requests per second
        FlowRuleManager.loadRules(Collections.singletonList(rule));
        System.out.println("[规则已加载] 流量控制: " + FLOW_RESOURCE + " QPS <= 5");
    }

    /**
     * 初始化熔断降级规则：当慢调用（RT > 100 ms）比例超过 60% 时熔断 10 秒。
     * Initialize circuit-breaker rule: open circuit when slow-call ratio > 60%.
     */
    private static void initDegradeRule() {
        DegradeRule rule = new DegradeRule(DEGRADE_RESOURCE)
            .setGrade(CircuitBreakerStrategy.SLOW_REQUEST_RATIO.getType())
            .setCount(100)              // 慢调用 RT 阈值：100 ms / slow-call RT threshold: 100 ms
            .setSlowRatioThreshold(0.6) // 慢调用比例阈值：60% / slow-call ratio threshold: 60%
            .setMinRequestAmount(5)     // 触发熔断的最少请求数 / min requests before tripping
            .setStatIntervalMs(5000)    // 统计窗口：5 秒 / statistics window: 5 s
            .setTimeWindow(10);         // 熔断恢复时间：10 秒 / recovery timeout: 10 s
        DegradeRuleManager.loadRules(Collections.singletonList(rule));
        System.out.println("[规则已加载] 熔断降级: " + DEGRADE_RESOURCE + " 慢调用 > 60% 时熔断\n");
    }

    // -----------------------------------------------------------------------
    // 演示逻辑 / Demonstration logic
    // -----------------------------------------------------------------------

    /**
     * 在同一秒内发送 10 个请求，观察流量控制效果。
     * Send 10 requests in quick succession to observe flow-control behaviour.
     */
    private static void demonstrateFlowControl() {
        for (int i = 1; i <= 10; i++) {
            Entry entry = null;
            try {
                entry = SphU.entry(FLOW_RESOURCE);
                // 业务逻辑 / business logic
                flowPass.incrementAndGet();
                System.out.printf("  请求 #%02d → 通过 ✓  (pass total: %d)%n", i, flowPass.get());
            } catch (BlockException e) {
                // 请求被限流 / request blocked by flow control
                flowBlock.incrementAndGet();
                System.out.printf("  请求 #%02d → 限流 ✗  (block total: %d)%n", i, flowBlock.get());
            } finally {
                if (entry != null) {
                    entry.exit();
                }
            }
        }
        System.out.printf("%n[流控统计] 通过: %d, 限流: %d (共 10 个请求)%n",
            flowPass.get(), flowBlock.get());
    }

    /**
     * 模拟慢请求使熔断器打开，随后观察熔断效果。
     * Simulate slow calls to trip the circuit breaker, then observe the open state.
     */
    private static void demonstrateCircuitBreaker() throws InterruptedException {
        // 阶段一：发送慢请求，使慢调用比例超过阈值，触发熔断
        // Phase 1: send slow requests to exceed the ratio threshold and trip the breaker
        System.out.println("[阶段 1] 发送慢请求，触发熔断...");
        for (int i = 1; i <= 8; i++) {
            Entry entry = null;
            try {
                entry = SphU.entry(DEGRADE_RESOURCE);
                degradePass.incrementAndGet();
                // 模拟耗时 200 ms 的慢调用（超过 100 ms 阈值）
                // Simulate a slow call: 200 ms > 100 ms threshold
                TimeUnit.MILLISECONDS.sleep(200);
                System.out.printf("  慢请求 #%d → 通过 (耗时 ~200 ms)%n", i);
            } catch (BlockException e) {
                degradeBlock.incrementAndGet();
                System.out.printf("  请求 #%d → 熔断拦截 ✗%n", i);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally {
                if (entry != null) {
                    entry.exit();
                }
            }
        }

        // 阶段二：再发请求，观察熔断器打开后的拦截行为
        // Phase 2: send more requests; expect them to be blocked with circuit open
        System.out.println("\n[阶段 2] 熔断器已打开，后续请求将被直接拒绝...");
        for (int i = 1; i <= 5; i++) {
            Entry entry = null;
            try {
                entry = SphU.entry(DEGRADE_RESOURCE);
                degradePass.incrementAndGet();
                System.out.printf("  请求 #%d → 通过%n", i);
            } catch (BlockException e) {
                degradeBlock.incrementAndGet();
                System.out.printf("  请求 #%d → 熔断拦截 ✗ (fast fail)%n", i);
            } finally {
                if (entry != null) {
                    entry.exit();
                }
            }
        }

        System.out.printf("%n[熔断统计] 通过: %d, 拦截: %d%n",
            degradePass.get(), degradeBlock.get());
    }
}
