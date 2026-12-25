/**
 * Day7: 分支结构、循环结构与随机数
 */
public class ControlFlowDemo {
    public static void main(String[] args) {
        // 1. 嵌套 if-else：三个数求最小值和最大值
        int num1 = 25, num2 = 15, num3 = 36;
        int min = num1;
        if (num2 < min) {
            min = num2;
        }
        if (num3 < min) {
            min = num3;
        }
        int max = num1;
        if (num2 > max) {
            max = num2;
        }
        if (num3 > max) {
            max = num3;
        }
        System.out.println("最小值：" + min + "，最大值：" + max);

        // 2. switch-case
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            default:
                System.out.println("其他日期");
        }

        // 3. 循环结构：for / while / do-while
        int sumFor = 0;
        for (int i = 1; i <= 5; i++) {
            sumFor += i;
        }
        System.out.println("for 累加 1~5 = " + sumFor);

        int j = 1;
        int sumWhile = 0;
        while (j <= 5) {
            sumWhile += j;
            j++;
        }
        System.out.println("while 累加 1~5 = " + sumWhile);

        int k = 1;
        do {
            System.out.println("do-while 第 " + k + " 次");
            k++;
        } while (k <= 2);

        // 4. 随机生成 [1, 100] 闭区间整数
        int low = 1, high = 100;
        int randomNum = (int) (Math.random() * (high - low + 1) + low);
        System.out.println("随机数 [1, 100]：" + randomNum);
    }
}
