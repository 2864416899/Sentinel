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

/**
 * Java 面向对象编程（OOP）演示。
 *
 * 涵盖：
 * <ul>
 *   <li>类与对象</li>
 *   <li>封装（getter / setter）</li>
 *   <li>继承（extends）</li>
 *   <li>多态（方法重写）</li>
 *   <li>抽象类与接口</li>
 * </ul>
 */
public class OopDemo {

    // ==================== 接口 ====================

    interface Describable {
        String describe();
    }

    // ==================== 抽象类 ====================

    static abstract class Animal implements Describable {
        private final String name;
        private final int age;

        Animal(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        abstract String speak();

        @Override
        public String describe() {
            return name + "（" + age + "岁）说：" + speak();
        }
    }

    // ==================== 继承 ====================

    static class Dog extends Animal {
        private final String breed;

        Dog(String name, int age, String breed) {
            super(name, age);
            this.breed = breed;
        }

        @Override
        String speak() {
            return "汪汪！";
        }

        public String getBreed() {
            return breed;
        }

        @Override
        public String describe() {
            return super.describe() + " [品种: " + breed + "]";
        }
    }

    static class Cat extends Animal {
        private final boolean isIndoor;

        Cat(String name, int age, boolean isIndoor) {
            super(name, age);
            this.isIndoor = isIndoor;
        }

        @Override
        String speak() {
            return "喵喵~";
        }

        @Override
        public String describe() {
            return super.describe() + " [" + (isIndoor ? "家猫" : "野猫") + "]";
        }
    }

    // ==================== 主方法 ====================

    public static void main(String[] args) {
        System.out.println("========== Java 入门 - 面向对象 ==========\n");

        // 多态：父类引用指向子类对象
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("旺财", 3, "金毛"));
        animals.add(new Dog("小黑", 2, "拉布拉多"));
        animals.add(new Cat("咪咪", 1, true));
        animals.add(new Cat("大橘", 5, false));

        System.out.println("---------- 多态遍历 ----------");
        for (Animal animal : animals) {
            System.out.println(animal.describe());
        }
        System.out.println();

        // instanceof 类型检查
        System.out.println("---------- instanceof 类型判断 ----------");
        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                Dog dog = (Dog) animal;
                System.out.println(dog.getName() + " 是一只狗，品种：" + dog.getBreed());
            } else if (animal instanceof Cat) {
                System.out.println(animal.getName() + " 是一只猫");
            }
        }
        System.out.println();
    }
}
