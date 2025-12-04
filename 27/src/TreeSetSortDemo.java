import java.util.Scanner;
import java.util.TreeSet;

// 使用TreeSet实现整数自动升序排序
public class TreeSetSortDemo {
    public static void main(String[] args) {
        // 1. 创建TreeSet集合（默认升序排序，元素唯一）
        TreeSet<Integer> numSet = new TreeSet<>();

        // 2. 获取用户输入的整数（以空格分隔）
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一组整数（以空格分隔）：");
        String input = scanner.nextLine();
        scanner.close();

        // 3. 拆分输入字符串为单个数字字符串
        String[] numStrs = input.split(" ");
        for (String numStr : numStrs) {
            try {
                // 转换为整数并添加到TreeSet（自动排序、去重）
                int num = Integer.parseInt(numStr);
                numSet.add(num);
            } catch (NumberFormatException e) {
                System.out.println("忽略非整数输入：" + numStr);
            }
        }

        // 4. 输出排序后的结果
        System.out.println("\n升序排序结果（自动去重）：");
        for (int num : numSet) {
            System.out.print(num + " ");
        }
    }
}