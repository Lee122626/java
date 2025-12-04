import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

// TCP客户端：连接服务器，发送文本消息并接收响应
public class TCPClient {
    public static void main(String[] args) {
        // 服务器IP（本地测试用127.0.0.1）和端口
        String serverIp = "127.0.0.1";
        int port = 8888;

        try (Socket socket = new Socket(serverIp, port)) {
            System.out.println("已连接到服务器：" + serverIp + ":" + port);

            // 向服务器发送消息
            OutputStreamWriter out = new OutputStreamWriter(socket.getOutputStream());
            // 读取服务器响应
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 发送测试消息
            String sendMsg = "Hello TCP Server!";
            out.write(sendMsg + "\n"); // 换行符作为消息结束标记
            out.flush();
            System.out.println("客户端发送消息：" + sendMsg);

            // 接收服务器响应
            String serverResponse = in.readLine();
            System.out.println("收到服务器响应：" + serverResponse);

            // 关闭资源
            out.close();
            in.close();

        } catch (IOException e) {
            System.out.println("客户端异常：" + e.getMessage());
        }
    }
}