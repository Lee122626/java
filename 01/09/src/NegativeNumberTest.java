/**
 * 测试类：演示自定义异常的抛出和捕获流程
 */
public class NegativeNumberTest {
    public static void main(String[] args) {
        System.out.println("===== 非负整数输入测试（自定义异常演示）=====");

        try {
            // 调用工具类方法，可能抛出自定义异常和非法参数异常
            int age = NumberInputUtil.getNonNegativeInt("请输入您的年龄：");
            int score = NumberInputUtil.getNonNegativeInt("请输入您的考试分数：");

            // 输入合法时，执行正常逻辑
            System.out.println("\n===== 输入结果 =====");
            System.out.println("您的年龄：" + age + " 岁");
            System.out.println("您的考试分数：" + score + " 分");
            System.out.println("输入全部合法，程序正常执行完毕！");

        } catch (NegativeNumberException e) {
            // 捕获自定义异常（输入负数）
            System.out.println("\n【自定义负数异常】" + e.getMessage());
        } catch (IllegalArgumentException e) {
            // 捕获系统异常（输入非整数）
            System.out.println("\n【系统参数异常】" + e.getMessage());
        } catch (Exception e) {
            // 兜底捕获其他未知异常
            System.out.println("\n【未知异常】" + e.getMessage());
        } finally {
            // 最终执行：无论是否发生异常，都关闭扫描器
            NumberInputUtil.closeScanner();
        }
    }
}