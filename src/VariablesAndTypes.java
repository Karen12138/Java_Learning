/**
 * Day3-Day5: 基本数据类型、类型转换、String 与进制
 */
public class VariablesAndTypes {
    public static void main(String[] args) {
        // 基本数据类型
        byte b1 = 127;
        short s1 = 23;
        int i1 = 12345;
        long l1 = 12345678L;
        float f1 = 3.14f;
        double d1 = 12.3;
        char c1 = 'a';
        boolean flag = true;

        System.out.println("b1=" + b1 + ", s1=" + s1 + ", i1=" + i1 + ", l1=" + l1);
        System.out.println("f1=" + f1 + ", d1=" + d1 + ", c1=" + c1 + ", flag=" + flag);

        // 自动类型转换：byte/short/char 运算结果提升为 int
        int sum = b1 + s1;
        System.out.println("b1 + s1 = " + sum);

        // 强制类型转换：可能丢失精度
        int truncated = (int) d1;
        System.out.println("(int) 12.3 = " + truncated);

        // String 拼接与解析
        System.out.println(1 + 2 + "abc");   // 3abc
        System.out.println("abc" + 1 + 2);   // abc12
        int parsed = Integer.parseInt("42");
        System.out.println("parsed = " + parsed);

        // 多进制字面量（打印默认输出十进制）
        int bin = 0b01001;
        int hex = 0x132f;
        int oct = 01237;
        System.out.println("bin=" + bin + ", hex=" + hex + ", oct=" + oct);
    }
}
