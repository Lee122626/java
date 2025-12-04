import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

// 极简文件读写程序
public class SimpleFileIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filePath = "test.txt"; // 文件保存在项目根目录

        // 1. 写入内容
        System.out.print("请输入要写入文件的内容：");
        String content = sc.nextLine();
        try (FileWriter writer = new FileWriter(filePath, false)) { // false=覆盖写入
            writer.write(content);
            System.out.println("内容已写入文件！");
        } catch (IOException e) {
            System.out.println("写入失败：" + e.getMessage());
        }

        // 2. 读取并输出内容
        System.out.println("\n读取文件内容：");
        try (FileReader reader = new FileReader(filePath)) {
            char[] buf = new char[1024]; // 缓冲区
            int len = reader.read(buf);
            System.out.println(new String(buf, 0, len));
        } catch (IOException e) {
            System.out.println("读取失败：" + e.getMessage());
        }

        sc.close();
    }
}