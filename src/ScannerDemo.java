import java.util.Scanner;

/**
 * Day7: Scanner 键盘输入示例
 */
public class ScannerDemo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("请输入姓名：");
        String name = scan.next();

        System.out.print("请输入年龄：");
        int age = scan.nextInt();

        System.out.print("请输入体重(kg)：");
        double weight = scan.nextDouble();

        System.out.print("是否单身(true/false)：");
        boolean isSingle = scan.nextBoolean();

        System.out.println("注册信息 -> 姓名：" + name + "，年龄：" + age
                + "，体重：" + weight + "kg，单身：" + isSingle);

        scan.close();
    }
}
