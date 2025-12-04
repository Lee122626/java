import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class ArrayListDeduplication {
    public static void main(String[] args) {
        // 1. 创建Scanner和ArrayList
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> originalList = new ArrayList<>();

        // 2. 提示用户输入（明确终止方式）
        System.out.println("请输入数字，每个数字按回车，输入0结束：");
        while (true) {
            // 确保输入是整数
            if (!scanner.hasNextInt()) {
                System.out.println("输入错误！请输入整数，输入0结束。");
                scanner.next(); // 清空错误输入
                continue;
            }
            int num = scanner.nextInt();
            if (num == 0) { // 输入0终止
                break;
            }
            originalList.add(num); // 存入集合
        }

        // 3. 输出原集合
        System.out.println("\n原集合（含重复）：" + originalList);

        // 4. 核心去重（HashSet方式，最简单）
        HashSet<Integer> tempSet = new HashSet<>(originalList);
        ArrayList<Integer> uniqueList = new ArrayList<>(tempSet);

        // 5. 输出去重结果
        System.out.println("去重后的集合：" + uniqueList);

        scanner.close(); // 关闭Scanner
    }
}