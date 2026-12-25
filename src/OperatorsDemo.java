/**
 * Day6: 算术、赋值、比较、逻辑、位、条件运算符
 */
public class OperatorsDemo {
    public static void main(String[] args) {
        // 算术运算符与自增易错点
        int i = 1;
        int j = i++ + ++i * i++; // 1 + 3 * 3 = 10
        System.out.println("j = " + j);

        int m = 2;
        m = m++; // 先暂存旧值 2，m 自增为 3，再赋回 2
        System.out.println("m = " + m);

        // 扩展赋值运算符
        int n = 10;
        n += 5;
        System.out.println("n = " + n);

        // 逻辑运算符（短路示例）
        int x = 1;
        boolean shortCircuit = false && (++x > 0);
        System.out.println("shortCircuit=" + shortCircuit + ", x=" + x); // x 仍为 1

        // 位运算符
        int a = 6; // 二进制 0110
        int b = 3; // 二进制 0011
        System.out.println("a & b = " + (a & b));   // 2
        System.out.println("a | b = " + (a | b));   // 7
        System.out.println("a ^ b = " + (a ^ b));   // 5
        System.out.println("a << 1 = " + (a << 1)); // 12
        System.out.println("a >> 1 = " + (a >> 1)); // 3

        // 条件（三元）运算符
        int max = (a > b) ? a : b;
        String desc = (a > b) ? "a 更大" : "b 更大或相等";
        System.out.println("max=" + max + ", desc=" + desc);
    }
}
