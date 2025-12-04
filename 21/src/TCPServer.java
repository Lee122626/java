import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

// TCP服务器端：监听端口，接收客户端消息并回显
public class TCPServer {
    public static void main(String[] args) {
        // 监听端口（建议选1024以上，避免占用系统端口）
        int port = 8888;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("服务器已启动，监听端口：" + port + "，等待客户端连接...");

            // 阻塞等待客户端连接
            Socket clientSocket = serverSocket.accept();
            System.out.println("客户端已连接：" + clientSocket.getInetAddress());

            // 读取客户端发送的消息
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            // 向客户端发送响应
            OutputStreamWriter out = new OutputStreamWriter(clientSocket.getOutputStream());

            // 接收客户端消息
            String clientMsg = in.readLine();
            System.out.println("收到客户端消息：" + clientMsg);

            // 回显消息给客户端
            String response = "服务器已收到：" + clientMsg;
            out.write(response + "\n"); // 换行符作为消息结束标记
            out.flush(); // 强制刷新缓冲区，确保消息发送

            // 关闭资源
            in.close();
            out.close();
            clientSocket.close();
            System.out.println("与客户端连接已关闭");

        } catch (IOException e) {
            System.out.println("服务器异常：" + e.getMessage());
        }
    }
}