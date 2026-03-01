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
package com.alibaba.csp.sentinel.demo.introduction;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;

/**
 * Sentinel 快速入门示例。
 *
 * 演示 Sentinel 最核心的用法：
 * <ol>
 *   <li>定义资源（使用 SphU.entry）</li>
 *   <li>配置流控规则（FlowRule）</li>
 *   <li>观察流量控制效果</li>
 * </ol>
 *
 * 运行后可以看到：当 QPS 超过阈值时，多余的请求会被 Sentinel 拦截。
 */
public class SentinelQuickStartDemo {

    private static final String RESOURCE_NAME = "HelloWorld";

    public static void main(String[] args) {
        System.out.println("========== Sentinel 快速入门 ==========\n");

        // 第一步：配置流控规则
        initFlowRules();
        System.out.println("[1] 流控规则已加载：资源 '" + RESOURCE_NAME + "' 限制 QPS = 5\n");

        // 第二步：模拟请求
        System.out.println("[2] 发送 10 次请求，观察哪些被放行、哪些被拦截：");
        int passCount = 0;
        int blockCount = 0;

        for (int i = 1; i <= 10; i++) {
            Entry entry = null;
            try {
                entry = SphU.entry(RESOURCE_NAME);
                // 请求通过
                passCount++;
                System.out.println("  请求 #" + i + " -> 通过 ✓");
            } catch (BlockException e) {
                // 请求被限流
                blockCount++;
                System.out.println("  请求 #" + i + " -> 被限流 ✗");
            } finally {
                if (entry != null) {
                    entry.exit();
                }
            }
        }

        System.out.println();
        System.out.println("[3] 结果统计：");
        System.out.println("  通过: " + passCount + " 次");
        System.out.println("  限流: " + blockCount + " 次");
        System.out.println();
        System.out.println("结论：Sentinel 通过流控规则，将 QPS 限制在 5 以内，");
        System.out.println("      超出阈值的请求被自动拦截，保护后端服务不被打垮。");
    }

    /**
     * 配置流控规则：限制 "HelloWorld" 资源的 QPS 为 5。
     */
    private static void initFlowRules() {
        List<FlowRule> rules = new ArrayList<>();
        FlowRule rule = new FlowRule();
        rule.setResource(RESOURCE_NAME);
        rule.setGrade(RuleConstant.FLOW_GRADE_QPS);
        rule.setCount(5);
        rules.add(rule);
        FlowRuleManager.loadRules(rules);
    }
}
