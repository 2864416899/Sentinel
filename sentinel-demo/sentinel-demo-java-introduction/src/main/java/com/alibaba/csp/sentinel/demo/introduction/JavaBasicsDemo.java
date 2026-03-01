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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Java 基础语法演示。
 *
 * 本示例涵盖：
 * <ul>
 *   <li>基本数据类型与变量</li>
 *   <li>字符串操作</li>
 *   <li>数组</li>
 *   <li>条件与循环</li>
 *   <li>集合框架（List / Map）</li>
 * </ul>
 *
 * 运行方式：直接执行 main 方法即可在控制台查看输出。
 */
public class JavaBasicsDemo {

    public static void main(String[] args) {
        System.out.println("========== Java 入门 - 基础语法 ==========\n");

        dataTypesDemo();
        stringDemo();
        arrayDemo();
        controlFlowDemo();
        collectionDemo();
    }

    // ==================== 1. 基本数据类型 ====================

    private static void dataTypesDemo() {
        System.out.println("---------- 1. 基本数据类型 ----------");

        byte   byteVal   = 127;                  // 8 位有符号整数，范围 -128 ~ 127
        short  shortVal  = 32767;                 // 16 位
        int    intVal    = 2_147_483_647;         // 32 位，可用下划线分隔提高可读性
        long   longVal   = 9_223_372_036_854_775_807L; // 64 位，后缀 L
        float  floatVal  = 3.14F;                 // 32 位浮点，后缀 F
        double doubleVal = 3.141592653589793;     // 64 位浮点
        char   charVal   = 'A';                   // 16 位 Unicode 字符
        boolean boolVal  = true;                  // true / false

        System.out.println("byte    : " + byteVal);
        System.out.println("short   : " + shortVal);
        System.out.println("int     : " + intVal);
        System.out.println("long    : " + longVal);
        System.out.println("float   : " + floatVal);
        System.out.println("double  : " + doubleVal);
        System.out.println("char    : " + charVal);
        System.out.println("boolean : " + boolVal);
        System.out.println();
    }

    // ==================== 2. 字符串 ====================

    private static void stringDemo() {
        System.out.println("---------- 2. 字符串操作 ----------");

        String greeting = "Hello, Java!";
        System.out.println("原始字符串 : " + greeting);
        System.out.println("长度       : " + greeting.length());
        System.out.println("大写       : " + greeting.toUpperCase());
        System.out.println("子串(0,5)  : " + greeting.substring(0, 5));
        System.out.println("包含'Java' : " + greeting.contains("Java"));
        System.out.println("替换       : " + greeting.replace("Java", "World"));

        // StringBuilder 适合频繁拼接
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i);
            if (i < 5) {
                sb.append(" -> ");
            }
        }
        System.out.println("StringBuilder: " + sb.toString());
        System.out.println();
    }

    // ==================== 3. 数组 ====================

    private static void arrayDemo() {
        System.out.println("---------- 3. 数组 ----------");

        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("数组元素: ");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();
        System.out.println("数组长度: " + numbers.length);
        System.out.println("第3个元素: " + numbers[2]);

        // 二维数组
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("矩阵[1][2] = " + matrix[1][2]);
        System.out.println();
    }

    // ==================== 4. 条件与循环 ====================

    private static void controlFlowDemo() {
        System.out.println("---------- 4. 条件与循环 ----------");

        // if-else
        int score = 85;
        String grade;
        if (score >= 90) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else {
            grade = "D";
        }
        System.out.println("分数 " + score + " -> 等级 " + grade);

        // switch
        String day = "MONDAY";
        switch (day) {
            case "MONDAY":
            case "TUESDAY":
            case "WEDNESDAY":
            case "THURSDAY":
            case "FRIDAY":
                System.out.println(day + " 是工作日");
                break;
            default:
                System.out.println(day + " 是周末");
        }

        // for 循环
        System.out.print("for 循环 (1-5): ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // while 循环
        System.out.print("while 循环 (倒计时): ");
        int count = 5;
        while (count > 0) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();
        System.out.println();
    }

    // ==================== 5. 集合框架 ====================

    private static void collectionDemo() {
        System.out.println("---------- 5. 集合框架 ----------");

        // List
        List<String> fruits = new ArrayList<>();
        fruits.add("苹果");
        fruits.add("香蕉");
        fruits.add("橙子");
        fruits.add("葡萄");
        System.out.println("水果列表: " + fruits);
        System.out.println("第2个水果: " + fruits.get(1));
        fruits.remove("香蕉");
        System.out.println("移除香蕉后: " + fruits);

        // Map
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("苹果", 50);
        inventory.put("橙子", 30);
        inventory.put("葡萄", 20);
        System.out.println("库存 Map: " + inventory);
        System.out.println("苹果库存: " + inventory.get("苹果"));

        // 遍历 Map
        System.out.println("遍历库存:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue() + " 个");
        }
        System.out.println();
    }
}
