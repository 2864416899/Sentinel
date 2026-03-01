# Java 入门指南

本模块是一个面向 Java 初学者的入门教程，包含可直接运行的示例代码，帮助你快速掌握 Java 基础知识，并了解 Sentinel 的核心用法。

---

## 目录

1. [环境准备](#环境准备)
2. [Java 基础语法](#java-基础语法)
3. [面向对象编程](#面向对象编程oop)
4. [异常处理](#异常处理)
5. [Sentinel 快速入门](#sentinel-快速入门)

---

## 环境准备

### 安装 JDK

1. 下载并安装 [JDK 8](https://www.oracle.com/java/technologies/javase-jdk8-downloads.html) 或更高版本
2. 验证安装：
   ```bash
   java -version
   javac -version
   ```

### 构建项目

在项目根目录执行：
```bash
mvn clean compile -pl sentinel-demo/sentinel-demo-java-introduction -am
```

---

## Java 基础语法

> 示例代码：`JavaBasicsDemo.java`

### 基本数据类型

Java 有 8 种基本数据类型：

| 类型      | 大小   | 范围/说明                   | 示例                  |
|-----------|--------|----------------------------|-----------------------|
| `byte`    | 8 位   | -128 ~ 127                 | `byte b = 127;`       |
| `short`   | 16 位  | -32768 ~ 32767             | `short s = 100;`      |
| `int`     | 32 位  | 约 ±21 亿                  | `int i = 42;`         |
| `long`    | 64 位  | 非常大的整数               | `long l = 100L;`      |
| `float`   | 32 位  | 单精度浮点                 | `float f = 3.14F;`    |
| `double`  | 64 位  | 双精度浮点                 | `double d = 3.14;`    |
| `char`    | 16 位  | Unicode 字符               | `char c = 'A';`       |
| `boolean` | -      | `true` 或 `false`          | `boolean b = true;`   |

### 字符串

```java
String s = "Hello, Java!";
s.length();           // 长度
s.toUpperCase();      // 转大写
s.substring(0, 5);    // 截取子串
s.contains("Java");   // 是否包含
s.replace("Java", "World"); // 替换
```

频繁拼接字符串时，使用 `StringBuilder` 以提高性能：
```java
StringBuilder sb = new StringBuilder();
sb.append("Hello");
sb.append(" World");
String result = sb.toString();
```

### 数组

```java
// 声明并初始化
int[] numbers = {10, 20, 30, 40, 50};

// 访问元素（下标从 0 开始）
int first = numbers[0]; // 10

// 遍历
for (int n : numbers) {
    System.out.println(n);
}
```

### 条件语句

```java
if (score >= 90) {
    grade = "A";
} else if (score >= 80) {
    grade = "B";
} else {
    grade = "C";
}
```

### 循环

```java
// for 循环
for (int i = 0; i < 10; i++) {
    System.out.println(i);
}

// while 循环
while (condition) {
    // ...
}

// 增强 for（for-each）
for (String item : list) {
    System.out.println(item);
}
```

### 集合框架

```java
// List - 有序、可重复
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.get(0); // "A"

// Map - 键值对
Map<String, Integer> map = new HashMap<>();
map.put("apple", 3);
map.get("apple"); // 3
```

---

## 面向对象编程（OOP）

> 示例代码：`OopDemo.java`

### 核心概念

| 概念   | 说明                         | 关键字/语法             |
|--------|------------------------------|------------------------|
| 封装   | 隐藏内部细节，暴露公共接口   | `private` / `getter`   |
| 继承   | 子类继承父类的属性和方法     | `extends`              |
| 多态   | 同一方法在不同子类有不同行为 | 方法重写 `@Override`   |
| 抽象   | 定义规范，延迟到子类实现     | `abstract` / `interface` |

### 类与对象

```java
public class Dog {
    private String name;  // 封装：私有字段

    public Dog(String name) {  // 构造方法
        this.name = name;
    }

    public String getName() {  // getter
        return name;
    }
}

Dog dog = new Dog("旺财");  // 创建对象
```

### 继承与多态

```java
abstract class Animal {
    abstract String speak();
}

class Dog extends Animal {
    @Override
    String speak() { return "汪汪！"; }
}

class Cat extends Animal {
    @Override
    String speak() { return "喵喵~"; }
}

// 多态：父类引用指向子类对象
Animal animal = new Dog();
animal.speak(); // "汪汪！"
```

### 接口

```java
interface Describable {
    String describe();
}

class Dog implements Describable {
    @Override
    public String describe() {
        return "我是一只狗";
    }
}
```

---

## 异常处理

> 示例代码：`ExceptionDemo.java`

### try-catch-finally

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("捕获异常: " + e.getMessage());
} finally {
    System.out.println("始终执行");
}
```

### 自定义异常

```java
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// 使用
void withdraw(double amount) throws InsufficientBalanceException {
    if (amount > balance) {
        throw new InsufficientBalanceException("余额不足");
    }
}
```

### try-with-resources（Java 7+）

自动关闭实现了 `AutoCloseable` 的资源：
```java
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line = reader.readLine();
} catch (IOException e) {
    e.printStackTrace();
}
```

---

## Sentinel 快速入门

> 示例代码：`SentinelQuickStartDemo.java`

Sentinel 是阿里巴巴开源的流量治理组件，核心功能包括流量控制、熔断降级和系统保护。

### 三步上手

**第一步：定义资源**
```java
Entry entry = null;
try {
    entry = SphU.entry("HelloWorld");
    // 被保护的业务逻辑
} catch (BlockException e) {
    // 请求被限流时的处理
} finally {
    if (entry != null) {
        entry.exit();
    }
}
```

**第二步：配置规则**
```java
List<FlowRule> rules = new ArrayList<>();
FlowRule rule = new FlowRule();
rule.setResource("HelloWorld");        // 资源名
rule.setGrade(RuleConstant.FLOW_GRADE_QPS); // 按 QPS 限流
rule.setCount(5);                       // 阈值为 5
rules.add(rule);
FlowRuleManager.loadRules(rules);
```

**第三步：运行观察**

运行 `SentinelQuickStartDemo`，可以看到当 QPS 超过 5 时，多余的请求被拦截。

---

## 运行示例

每个 Demo 类都有 `main` 方法，可以在 IDE 中直接右键运行，或使用命令行：

```bash
# 编译
mvn clean compile -pl sentinel-demo/sentinel-demo-java-introduction -am

# 运行基础语法示例
mvn exec:java -pl sentinel-demo/sentinel-demo-java-introduction \
  -Dexec.mainClass="com.alibaba.csp.sentinel.demo.introduction.JavaBasicsDemo"

# 运行面向对象示例
mvn exec:java -pl sentinel-demo/sentinel-demo-java-introduction \
  -Dexec.mainClass="com.alibaba.csp.sentinel.demo.introduction.OopDemo"

# 运行异常处理示例
mvn exec:java -pl sentinel-demo/sentinel-demo-java-introduction \
  -Dexec.mainClass="com.alibaba.csp.sentinel.demo.introduction.ExceptionDemo"

# 运行 Sentinel 快速入门示例
mvn exec:java -pl sentinel-demo/sentinel-demo-java-introduction \
  -Dexec.mainClass="com.alibaba.csp.sentinel.demo.introduction.SentinelQuickStartDemo"
```

---

## 下一步学习

- 查看 `sentinel-demo-basic` 了解更多 Sentinel 用法（流控、熔断、系统保护）
- 阅读 [Sentinel 官方文档](https://sentinelguard.io/zh-cn/docs/introduction.html)
- 学习 Java 进阶：泛型、Lambda、Stream API、多线程
