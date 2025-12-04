import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// 使用HashMap统计字符串中每个字符的出现次数
public class CharCountWithHashMap {
    public static void main(String[] args) {
        // 1. 获取用户输入的字符串
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个字符串：");
        String input = scanner.nextLine();
        scanner.close();

        // 2. 定义HashMap存储字符-次数映射（Key:字符，Value:出现次数）
        Map<Character, Integer> charCountMap = new HashMap<>();

        // 3. 遍历字符串，统计每个字符的次数
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            // 方式1：基础判断（新手易理解）
            if (charCountMap.containsKey(c)) {
                // 字符已存在，次数+1
                charCountMap.put(c, charCountMap.get(c) + 1);
            } else {
                // 字符首次出现，初始化次数为1
                charCountMap.put(c, 1);
            }

            // 方式2：简化写法（一行搞定，推荐）
            // charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // 4. 输出统计结果
        System.out.println("\n字符出现次数统计：");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            System.out.println("字符 '" + entry.getKey() + "'：" + entry.getValue() + " 次");
        }
    }
}