import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

// 统计文本文件中的单词数量
public class WordCountInFile {
    public static void main(String[] args) {
        // 文件路径（替换为你的文本文件路径，如 "D:/test.txt"）
        String filePath = "test.txt";
        int wordCount = 0;

        // 缓冲流读取文件，逐行处理
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // 逐行读取文件内容
            while ((line = br.readLine()) != null) {
                // 按非字母数字拆分（正则：\\W+ 匹配所有非单词字符，_也会被匹配，如需保留_用[^a-zA-Z0-9_]+）
                String[] words = line.split("\\W+");
                // 遍历拆分结果，过滤空字符串（如连续分隔符导致的空元素）
                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordCount++;
                    }
                }
            }
            System.out.println("文件中单词总数：" + wordCount);
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
    }
}