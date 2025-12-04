import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        // 1. 创建 Scanner 对象，用于接收用户输入1
        Scanner scanner = new Scanner(System.in);

        // 2. 提示用户输入第一个数字
        System.out.print("请输入第一个数字：");
        // 校验第一个数字是否合法（必须是整数或小数）
        if (!scanner.hasNextDouble()) {
            System.out.println("输入错误！第一个数字必须是整数或小数（例如：10、3.14）。");
            scanner.close();
            return; // 直接结束程序
        }
        double num1 = scanner.nextDouble(); // 读取第一个数字（支持小数）

        // 3. 提示用户输入运算符
        System.out.print("请输入运算符（支持：+、-、×、*、÷、/）：");
        String operator = scanner.next(); // 读取运算符（字符串形式，避免漏读）

        // 4. 提示用户输入第二个数字
        System.out.print("请输入第二个数字：");
        // 校验第二个数字是否合法
        if (!scanner.hasNextDouble()) {
            System.out.println("输入错误！第二个数字必须是整数或小数（例如：5、2.5）。");
            scanner.close();
            return;
        }
        double num2 = scanner.nextDouble(); // 读取第二个数字

        // 5. 运算逻辑处理 + 结果存储
        double result = 0.0;
        boolean isLegalOperator = true; // 标记运算符是否合法

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "×":
            case "*": // 支持两种乘法符号（× 和 *）
                result = num1 * num2;
                break;
            case "÷":
            case "/": // 支持两种除法符号（÷ 和 /）
                // 处理除数为 0 的异常
                if (num2 == 0) {
                    System.out.println("错误！除数不能为 0，请重新运行程序。");
                    scanner.close();
                    return;
                }
                result = num1 / num2;
                break;
            default:
                // 非法运算符处理
                isLegalOperator = false;
                System.out.println("输入错误！仅支持 +、-、×、*、÷、/ 六种运算符。");
        }

        // 6. 输出运算结果（仅当运算符合法时）
        if (isLegalOperator) {
            // 格式化输出，保留 2 位小数（更美观）
            System.out.printf("运算结果：%.2f %s %.2f = %.2f%n", num1, operator, num2, result);
        }

        // 7. 关闭 Scanner，释放资源
        scanner.close();
    }
}