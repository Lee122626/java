import java.util.Scanner;

/**
 * 数字输入工具类：负责接收用户输入，校验负数并抛异常
 */
public class NumberInputUtil {
    // 扫描器对象：用于读取用户输入
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * 接收用户输入的整数，若为负数则抛出自定义异常
     * @param prompt 输入提示信息（如"请输入年龄"）
     * @return 合法的非负整数
     * @throws NegativeNumberException 输入负数时抛出
     */
    public static int getNonNegativeInt(String prompt) throws NegativeNumberException {
        System.out.print(prompt); // 提示用户输入

        // 第一步：校验输入是否为整数
        if (!scanner.hasNextInt()) {
            scanner.next(); // 清空非法输入，避免死循环
            throw new IllegalArgumentException("输入格式错误！请输入有效的整数。");
        }

        // 第二步：获取输入的整数并校验是否为负数
        int inputNum = scanner.nextInt();
        if (inputNum < 0) {
            // 输入负数，抛出自定义异常（可选择无参或带参构造）
            throw new NegativeNumberException("输入错误：您输入的 " + inputNum + " 是负数，不允许使用！");
        }

        return inputNum; // 输入合法，返回非负整数
    }

    // 关闭扫描器（可选，测试结束后调用）
    public static void closeScanner() {
        scanner.close();
    }
}