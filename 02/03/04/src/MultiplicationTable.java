public class MultiplicationTable {
    // main 方法：程序的入口（必须有，否则无法运行）
    public static void main(String[] args) {
        // 外层循环：控制行数（1-9行）
        for (int i = 1; i <= 9; i++) {
            // 内层循环：控制每行的列数（第 i 行有 i 个表达式）
            for (int j = 1; j <= i; j++) {
                // 格式化输出：%d 表示整数，\t 制表符确保对齐
                System.out.printf("%d×%d=%d\t", j, i, j * i);
            }
            // 每行结束后换行
            System.out.println();
        }
    }
}