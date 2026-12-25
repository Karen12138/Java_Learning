# Java_Learning 记录学习 Java 过程

> 参考教程：[Bilibili Java 入门教程 (Day1 2023/10/31)](https://www.bilibili.com/video/BV1PY411e7J6?p=14&vd_source=33207922e975d5ad1770261da92cead1)

---

## Day1 2023/10/31 — 命令行执行 Java 文件

1. **编写**：将源码写入 `.java` 后缀文件。
2. **编译**：使用 `javac 文件名.java` 生成 `类名.class` 字节码文件。
3. **运行**：使用 `java 类名`（不带 `.class` 后缀，注意大小写）运行程序。

```java
/*
 * 1. class 是类，后面接类名（建议使用大驼峰命名，首字母大写）
 * 2. main() 方法格式固定，表示程序入口：
 *    public static void main(String[] args)
 * 3. Java 严格区分大小写。
 *    注意：在 Windows/macOS 等默认不区分大小写的文件系统上，
 *    仅大小写不同的 .class 文件会互相覆盖，因此建议程序内类名不要只靠大小写区分。
 * 4. System.out.println(); 输出并换行
 *    System.out.print();   输出不换行
 * 5. 执行语句以英文分号 ; 结尾
 * 6. 一个源文件中可以声明多个 class，编译时会生成对应类名的多个 .class 文件
 * 7. 如果 class 前加 public，类名必须与源文件名一致；一个源文件最多只能有一个 public 类
 */
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("hello, world");
    }
}

class HelloJava {
    public static void main(String[] args) {
        System.out.println("hello, java");
    }
}
```

---

## Day2 2023/11/08 — 注释与基础输出

### 1. 注释类型

1. 单行注释：`// ...`
2. 多行注释：`/* ... */`
3. 文档注释（Java 特有）：`/** ... */`，可被 JDK 提供的 `javadoc` 工具解析，生成网页格式的说明文档。

### 2. 内存泄漏和内存溢出

内存泄漏（Memory Leak）和内存溢出（OutOfMemoryError）也会在 Java 程序中出现。

### 3. 小案例练手

```java
// 1. 个人信息输出
public class PersonInfo {
    public static void main(String[] args) {
        System.out.println("姓名：Karen");
        System.out.println(); // 换行操作
        System.out.println("年龄：23");
        System.out.println("住址：上海大学");
    }
}
// 2. 常用转义字符：\n 换行符，\t 制表符（通常对齐到 4 或 8 个字符宽）
```

---

## Day3 2023/11/09 — 第二章 变量与运算符

### 1. 关键字

1. 全部都是小写字母。
2. Java 有 50 个保留关键字（含 `goto`、`const` 两个保留字；新版本中还有 `var`、`record` 等上下文关键字）。

### 2. 标识符

Java 中包名、类名、接口名、变量名、方法名、常量名等命名时使用的字符序列称为标识符。  
技巧：凡是自己起名字的地方都叫标识符。

**命名规则（必须遵守）：**
- 由 26 个英文字母、数字 `0-9`、下划线 `_` 和 `$` 组成
- 数字不能开头
- 不能使用关键字和保留字，但可以包含它们
- 不能包含空格

**命名规范（推荐遵守）：**
- **包名**：多单词时所有字母都小写（如 `com.example.demo`）
- **类名、接口名**：大驼峰，每个单词首字母大写（如 `HelloWorld`）
- **变量名、方法名**：小驼峰，首个单词小写，后续单词首字母大写（如 `studentName`）
- **常量名**：所有字母大写，多单词用下划线隔开（如 `MAX_VALUE`）

### 3. 变量

变量是内存中的存储区域，该区域内的数据在同一类型范围内可以不断变化。

> Java 变量声明三要素：`数据类型 变量名 = 变量值;`

#### 3.1 数据类型分类

1. **基本数据类型（8 种）**
   - 整型：`byte`、`short`、`int`、`long`
   - 浮点型：`float`、`double`
   - 字符型：`char`
   - 布尔型：`boolean`
2. **引用数据类型**
   - 类（`class`）
   - 数组（`array`）
   - 接口（`interface`）
   - 枚举（`enum`）
   - 注解（`annotation`）
   - 记录（`record`）

**整型：** `byte`（1 字节 = 8 bit）/ `short`（2 字节）/ `int`（4 字节）/ `long`（8 字节）

```java
class IntegerDemo {
    public static void main(String[] args) {
        byte b1 = 127;
        // byte b2 = 128; // 编译错误：超出 byte 范围 (-128 ~ 127)
        long l1 = 12345678L; // 声明 long 类型字面量建议加后缀 L（大写避免与数字 1 混淆）
        int i1 = 12345; // 大部分情况默认使用 int
        System.out.println("b1=" + b1 + ", i1=" + i1 + ", l1=" + l1);
    }
}
```

**浮点型：** `float`（4 字节）/ `double`（8 字节）

- `float`：单精度，声明字面量必须加后缀 `f` 或 `F`
- `double`：双精度，浮点字面量默认为 `double`，通常不需要后缀

```java
class FloatDemo {
    public static void main(String[] args) {
        float pi = 3.14f;
        float r1 = 1.2f;
        double r2 = 2.5;
        double area = pi * r2 * r2;
        System.out.println("r1=" + r1 + ", area=" + area);
    }
}
```

**字符型：** `char`（2 字节）

- 形式 1：单引号 `''`，内部有且仅有 1 个字符
- 形式 2：Unicode 值 `'\uXXXX'`（4 位十六进制）
- 形式 3：转义字符，如 `'\n'`、`'\t'`、`'\''`、`\\`
- 形式 4：直接赋值 ASCII / Unicode 整数值（如 `char c = 97;` 表示 `'a'`）

**布尔型：** `boolean`（只有 `true` 和 `false`），常用于条件判断和循环控制。

---

## Day4 2023/11/13 — 类型转换

### 3.2 自动类型转换（自动提升）

当容量小（表示范围小）的数据类型与容量大的数据类型做运算时，结果自动提升为容量大的数据类型：

```text
byte、short、char ---> int ---> long ---> float ---> double
```

- `byte`、`short`、`char` 之间（或自身）做运算时，结果类型一律是 `int`
- 自动提升不能从大范围到小范围

```java
class AutoConvertDemo {
    public static void main(String[] args) {
        byte b1 = 12;
        short s1 = 23;
        // s1 = s1 + 1;        // 编译错误：s1 + 1 是 int 类型，不能直接赋给 short
        // short s2 = b1 + s1; // 编译错误
        // byte b2 = b1 + s1;  // 编译错误
        int i1 = b1 + s1;      // 编译通过
        System.out.println(i1);
    }
}
```

### 3.3 强制类型转换

将容量大的数据类型强制转换为小容量，在数据前加上 `(目标类型)`。**注意：可能导致精度损失或数据溢出。**

```java
class ForceConvertDemo {
    public static void main(String[] args) {
        double d1 = 12.3;
        // int i1 = d1;       // 编译错误
        int i1 = (int) d1;    // 强转截断小数部分，结果为 12
        System.out.println(i1);
    }
}
```

---

## Day5 2023/11/14 — String 与进制

### 3.4 String 类型的基本使用

1. **基本理解**
   - `String` 属于引用数据类型（字符串）
   - 使用双引号 `""` 赋值（`char` 用单引号 `''`）
   - `""` 内可以有多个字符，也可以为空
   - 输出结果不带双引号
2. **基本数据类型与 String 的运算**
   - 基本数据类型与 `String` 只能做连接运算，使用 `+`
   - `+` 从左往右依次计算：遇到 `String` 之前执行数值加法，一旦遇到 `String`，后续 `+` 都执行字符串拼接
   - `String` 不能用 `(int)` 强制转换为基本数据类型，需使用包装类方法（如 `Integer.parseInt("123")`）
   - `char` 与数值类型做算术运算时按编码值计算；与 `String` 连接时直接拼接字符本身

### 3.5 二进制与多进制

```java
class BinaryTest {
    public static void main(String[] args) {
        int i1 = 123;     // 十进制
        int i2 = 0b01001; // 二进制（0b 开头）
        int i3 = 0x132f;  // 十六进制（0x 开头）
        int i4 = 01237;   // 八进制（0 开头）
        // 直接打印整数默认都以十进制输出
        System.out.println(i1 + ", " + i2 + ", " + i3 + ", " + i4);
    }
}
```

### 3.6 原码、反码、补码

1. 计算机底层数据使用二进制**补码**形式存储，**最高位是符号位**（`0` 为正，`1` 为负）。
2. 正数的原码、反码、补码相同，称为**三码合一**。
3. 负数的原码、反码、补码不同：
   - **原码**：十进制绝对值转二进制，最高位设为 `1`
   - **反码**：原码基础上，符号位不变，其余位取反（`0` 变 `1`，`1` 变 `0`）
   - **补码**：反码 `+ 1`

---

## Day6 2023/11/15 — 运算符

### 1. 算术运算符

- `+`、`-`、`*`、`/`、`%`（取余结果的符号与被取余数一致）
- 自增/自减：`a++`、`++a`、`a--`、`--a`

```java
class ArithmeticTest {
    public static void main(String[] args) {
        int i1 = 2;
        int i2 = 15;
        System.out.println("15 / 2 = " + (i2 / i1)); // 7
        System.out.println("15 % 2 = " + (i2 % i1)); // 1

        // a++：先取值参与运算，再自增 1
        int a1 = 2;
        int b1 = a1++;
        System.out.println("a1 = " + a1 + ", b1 = " + b1); // a1=3, b1=2

        // ++a：先自增 1，再取值参与运算
        int a2 = 2;
        int b2 = ++a2;
        System.out.println("a2 = " + a2 + ", b2 = " + b2); // a2=3, b2=3

        // 练习 1：1 + 3 * 3 = 10
        int i = 1;
        int j = i++ + ++i * i++;
        System.out.println("j = " + j);

        // 练习 2：m++ 先把旧值 2 暂存，m 自增为 3，再把旧值 2 赋回 m，最终输出 2
        int m = 2;
        m = m++;
        System.out.println("m = " + m);
    }
}
```

### 2. 赋值运算符

- 基础赋值：`=`
- 扩展赋值：`+=`、`-=`、`*=`、`/=`、`%=`（扩展赋值运算符会自动进行类型强转）

```java
class SetValueTest {
    public static void main(String[] args) {
        int i1 = 10;
        int a, b;
        a = b = 10;          // 连续赋值
        int c = 10, d = 20;  // 同时声明并赋值
        i1 += 5;             // 等价于 i1 = (int)(i1 + 5)
        System.out.println(i1 + ", " + a + ", " + b + ", " + c + ", " + d);
    }
}
```

### 3. 比较运算符

结果都是 `boolean` 类型（`true` 或 `false`）：
- `>`、`<`、`>=`、`<=`：仅适用于除 `boolean` 外的基本数据类型
- `==`、`!=`：适用于基本数据类型和引用数据类型（引用类型比较地址）

### 4. 逻辑运算符

操作数和结果均为 `boolean` 类型：
- `&` 和 `&&`：与（两边都为 `true` 结果才为 `true`）
- `|` 和 `||`：或（有一边为 `true` 结果就为 `true`）
- `!`：非（取反）
- `^`：异或（两边不同为 `true`，相同为 `false`）

**短路区别（开发中推荐 `&&` 和 `||`）：**
- `&&`：左边为 `false` 时，右边不再执行；`&` 仍会执行右边。
- `||`：左边为 `true` 时，右边不再执行；`|` 仍会执行右边。

### 5. 位运算符

直接对整数的二进制补码位进行运算：

| 运算符 | 含义 | 说明 |
| --- | --- | --- |
| `&` | 按位与 | 两位均为 `1` 才为 `1` |
| `\|` | 按位或 | 有一位为 `1` 即为 `1` |
| `^` | 按位异或 | 两位不同为 `1`，相同为 `0` |
| `~` | 按位取反 | `0` 变 `1`，`1` 变 `0`（含符号位） |
| `<<` | 左移 | 各二进制位左移，低位补 `0`（在未溢出时相当于乘 2ⁿ） |
| `>>` | 带符号右移 | 低位移出，高位补符号位（正补 `0`，负补 `1`） |
| `>>>` | 无符号右移 | 低位移出，高位一律补 `0` |

### 6. 条件运算符（三元运算符）

```text
(条件表达式) ? 表达式1 : 表达式2
```

1. 条件表达式的结果必须是 `boolean` 类型。
2. 条件为 `true` 执行并返回表达式 1，为 `false` 执行并返回表达式 2。
3. 表达式 1 和表达式 2 必须是相同或兼容的类型（可以是任意类型，不仅限于 `String`）。

---

## Day7 2023/11/23 — 流程控制、Scanner 与随机数

### 1. 顺序结构与分支结构

#### `if-else` 条件判断

```java
// 单分支
if (条件表达式) {
    执行语句;
}

// 双分支
if (条件表达式) {
    执行语句1;
} else {
    执行语句2;
}

// 多分支
if (条件表达式1) {
    执行语句1;
} else if (条件表达式2) {
    执行语句2;
} else if (条件表达式n) {
    执行语句n;
} else {
    兜底语句;
}
```

> - 条件之间为**互斥**关系时，顺序无所谓。
> - 条件之间为**包含**关系时，应遵循“**小上大下 / 子上父下**”，否则小范围条件永远不会被执行。
> - 语句块只有一条语句时 `{}` 可省略，但建议保留。

#### `switch-case` 选择结构

```java
switch (表达式) {
    case 常量1:
        执行语句1;
        break; // 跳出 switch；若省略 break，会继续向下“穿透”执行
    case 常量2:
        执行语句2;
        break;
    default:
        默认语句;
}
```

1. `switch` 表达式支持：`byte`、`short`、`char`、`int`、枚举（`enum`）、`String`。
2. `case` 后的值必须是常量，不能是变量或范围表达式。
3. `default` 子句可选，位置灵活；当没有匹配的 `case` 时执行。

### 2. 循环结构

Java 提供 `for`、`while`、`do-while` 三种循环语句：

```java
// 1. for 循环（适合已知循环次数）
for (int i = 1; i <= 5; i++) {
    System.out.println("for: " + i);
}

// 2. while 循环（先判断条件，再执行循环体）
int j = 1;
while (j <= 5) {
    System.out.println("while: " + j);
    j++;
}

// 3. do-while 循环（至少执行一次循环体，再判断条件）
int k = 1;
do {
    System.out.println("do-while: " + k);
    k++;
} while (k <= 5);
```

- `break`：结束当前所在的循环（或 `switch`）。
- `continue`：跳过本次循环剩余语句，直接进入下一次循环。

### 3. Scanner：键盘输入

使用步骤：
1. 导包：`import java.util.Scanner;`
2. 创建对象：`Scanner scan = new Scanner(System.in);`
3. 调用方法：`next()` / `nextInt()` / `nextDouble()` / `nextBoolean()` 等
4. 释放资源：`scan.close();`

```java
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("请输入姓名：");
        String name = scan.next();
        System.out.print("请输入年龄：");
        int age = scan.nextInt();
        System.out.println("注册的名字是 " + name + "，年龄：" + age);
        scan.close();
    }
}
```

### 4. 获取指定范围的随机数

`Math.random()` 生成 `[0.0, 1.0)` 区间内的随机 `double` 值：

```java
class RandomTest {
    public static void main(String[] args) {
        int a = 1;
        int b = 100;
        // 随机生成 [a, b] 闭区间内的整数
        int num = (int) (Math.random() * (b - a + 1) + a);
        System.out.println(num);
    }
}
```

---

## 练习代码

配套可运行的 Java 示例代码放在 [`src/`](src/) 目录下：

| 文件 | 对应内容 |
| --- | --- |
| [`src/HelloWorld.java`](src/HelloWorld.java) | Day1–Day2：基本程序结构、输出与转义字符 |
| [`src/VariablesAndTypes.java`](src/VariablesAndTypes.java) | Day3–Day5：基本类型、类型转换、`String` 拼接与进制 |
| [`src/OperatorsDemo.java`](src/OperatorsDemo.java) | Day6：算术/逻辑/位/条件运算符 |
| [`src/ControlFlowDemo.java`](src/ControlFlowDemo.java) | Day7：`if-else`、`switch-case`、循环与随机数 |
| [`src/ScannerDemo.java`](src/ScannerDemo.java) | Day7：`Scanner` 键盘输入示例 |

编译并运行示例（输出到已忽略的 `out/` 目录）：

```bash
javac -d out src/*.java
java -cp out HelloWorld
```
