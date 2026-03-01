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

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Java 异常处理演示。
 *
 * 涵盖：
 * <ul>
 *   <li>try-catch-finally</li>
 *   <li>多异常捕获</li>
 *   <li>自定义异常</li>
 *   <li>try-with-resources</li>
 *   <li>异常链</li>
 * </ul>
 */
public class ExceptionDemo {

    // ==================== 自定义异常 ====================

    static class InsufficientBalanceException extends Exception {
        private final double balance;
        private final double amount;

        InsufficientBalanceException(double balance, double amount) {
            super("余额不足：当前余额 " + balance + "，尝试取款 " + amount);
            this.balance = balance;
            this.amount = amount;
        }

        public double getBalance() {
            return balance;
        }

        public double getAmount() {
            return amount;
        }
    }

    // ==================== 简易银行账户 ====================

    static class BankAccount {
        private double balance;

        BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("存款金额必须大于 0，实际: " + amount);
            }
            balance += amount;
            System.out.println("  存入 " + amount + "，余额: " + balance);
        }

        void withdraw(double amount) throws InsufficientBalanceException {
            if (amount <= 0) {
                throw new IllegalArgumentException("取款金额必须大于 0，实际: " + amount);
            }
            if (amount > balance) {
                throw new InsufficientBalanceException(balance, amount);
            }
            balance -= amount;
            System.out.println("  取出 " + amount + "，余额: " + balance);
        }

        double getBalance() {
            return balance;
        }
    }

    // ==================== 主方法 ====================

    public static void main(String[] args) {
        System.out.println("========== Java 入门 - 异常处理 ==========\n");

        tryCatchDemo();
        customExceptionDemo();
        tryWithResourcesDemo();
    }

    private static void tryCatchDemo() {
        System.out.println("---------- 1. try-catch-finally ----------");

        try {
            int[] arr = {1, 2, 3};
            System.out.println("  访问 arr[5] ...");
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  捕获异常: " + e.getMessage());
        } finally {
            System.out.println("  finally 块始终执行");
        }

        // 多异常捕获（Java 7+）
        try {
            String text = null;
            System.out.println("  尝试操作 null 字符串 ...");
            System.out.println(text.length());
        } catch (NullPointerException | IllegalStateException e) {
            System.out.println("  捕获异常: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
        System.out.println();
    }

    private static void customExceptionDemo() {
        System.out.println("---------- 2. 自定义异常 ----------");

        BankAccount account = new BankAccount(100);
        try {
            account.deposit(50);
            account.withdraw(30);
            System.out.println("  尝试取款 200 ...");
            account.withdraw(200);
        } catch (InsufficientBalanceException e) {
            System.out.println("  捕获自定义异常: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("  参数错误: " + e.getMessage());
        }
        System.out.println();
    }

    private static void tryWithResourcesDemo() {
        System.out.println("---------- 3. try-with-resources ----------");

        // try-with-resources 自动关闭实现了 AutoCloseable 的资源
        try (BufferedReader reader = new BufferedReader(new FileReader("nonexistent.txt"))) {
            String line = reader.readLine();
            System.out.println("  读取到: " + line);
        } catch (FileNotFoundException e) {
            System.out.println("  文件不存在（预期异常）: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("  IO 异常: " + e.getMessage());
        }
        System.out.println("  资源在退出 try 块时自动关闭，无需手动 close()");
        System.out.println();
    }
}
