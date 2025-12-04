import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

// 读取并解析.properties配置文件
public class ReadPropertiesFile {
    public static void main(String[] args) {
        // 1. 创建Properties对象（专门用于处理键值对配置文件）
        Properties props = new Properties();
        // 配置文件路径（项目根目录下的config.properties）
        String configPath = "config.properties";

        // 2. 加载并读取配置文件
        try (InputStream input = new FileInputStream(configPath)) {
            // 加载文件流到Properties对象
            props.load(input);
            System.out.println("配置文件读取成功！\n");

            // 3. 读取指定配置项（支持默认值，避免键不存在时返回null）
            String dbUrl = props.getProperty("db.url");
            String dbUsername = props.getProperty("db.username");
            // 键不存在时返回默认值"unknown"
            String dbDriver = props.getProperty("db.driver", "unknown");
            String appName = props.getProperty("app.name");
            int appPort = Integer.parseInt(props.getProperty("app.port"));

            // 4. 输出配置内容
            System.out.println("=== 读取的配置信息 ===");
            System.out.println("数据库地址：" + dbUrl);
            System.out.println("数据库用户名：" + dbUsername);
            System.out.println("数据库驱动（默认值）：" + dbDriver);
            System.out.println("应用名称：" + appName);
            System.out.println("应用端口：" + appPort);

        } catch (IOException e) {
            System.out.println("读取配置文件失败：" + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("配置项类型转换失败：" + e.getMessage());
        }
    }
}