import java.util.Scanner; // 导入扫描器类，用于接收用户输入

public class LeapYear {
    public static void main(String[] args) {
        // 1. 创建 Scanner 对象，用于读取用户输入的年份
        Scanner scanner = new Scanner(System.in);

        // 2. 提示用户输入年份
        System.out.print("请输入一个年份（例如：2024）：");
        int year = scanner.nextInt(); // 读取用户输入的整数（年份）

        // 3. 闰年判断逻辑（核心）
        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        // 4. 输出判断结果
        if (isLeapYear) {
            System.out.printf("%d 年是闰年！%n", year);
        } else {
            System.out.printf("%d 年不是闰年！%n", year);
        }

        // 5. 关闭 Scanner（避免资源泄漏，好习惯）
        scanner.close();
    }
}