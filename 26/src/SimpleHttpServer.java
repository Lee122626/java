import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

// 简单HTTP服务器：处理GET请求并返回HTML响应
public class SimpleHttpServer {
    public static void main(String[] args) {
        // HTTP服务器监听8080端口（HTTP默认80，8080为常用备选）
        int port = 8080;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("简单HTTP服务器已启动，监听端口：" + port);
            System.out.println("访问地址：http://127.0.0.1:" + port);

            // 循环监听客户端连接（模拟持续运行的服务器）
            while (true) {
                // 阻塞等待客户端（浏览器）连接
                Socket clientSocket = serverSocket.accept();
                System.out.println("收到客户端连接：" + clientSocket.getInetAddress());

                // 处理客户端请求（单独逻辑，简化代码）
                handleHttpRequest(clientSocket);
            }
        } catch (IOException e) {
            System.out.println("服务器异常：" + e.getMessage());
        }
    }

    // 处理HTTP请求核心方法
    private static void handleHttpRequest(Socket clientSocket) {
        try (
                // 读取客户端请求数据
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                // 向客户端发送响应数据
                OutputStreamWriter out = new OutputStreamWriter(clientSocket.getOutputStream())
        ) {
            // 1. 解析HTTP请求行（仅处理第一行，提取请求方法和路径）
            String requestLine = in.readLine();
            if (requestLine == null || requestLine.isEmpty()) {
                return;
            }
            System.out.println("收到请求行：" + requestLine);

            // 拆分请求行（格式：GET /path HTTP/1.1）
            String[] requestParts = requestLine.split(" ");
            String method = requestParts[0];
            String path = requestParts[1];

            // 2. 仅处理GET请求，构造响应内容
            if ("GET".equalsIgnoreCase(method)) {
                // HTTP响应报文格式：状态行 + 响应头 + 空行 + 响应体
                String responseStatus = "HTTP/1.1 200 OK\r\n";
                // 响应头：指定内容类型（HTML）、编码
                String responseHeaders = "Content-Type: text/html; charset=UTF-8\r\n";
                // 空行（HTTP协议要求：响应头与响应体之间必须有一空行）
                String emptyLine = "\r\n";
                // 响应体（简单HTML页面，根据请求路径动态展示）
                String responseBody = "<html><head><title>Simple HTTP Server</title></head>" +
                        "<body><h1>欢迎访问简单HTTP服务器</h1>" +
                        "<p>请求路径：" + path + "</p>" +
                        "<p>请求方法：" + method + "</p>" +
                        "</body></html>";

                // 拼接完整响应报文并发送
                String response = responseStatus + responseHeaders + emptyLine + responseBody;
                out.write(response);
                out.flush();
            } else {
                // 非GET请求返回405 Method Not Allowed
                String errorResponse = "HTTP/1.1 405 Method Not Allowed\r\n" +
                        "Content-Type: text/html\r\n\r\n" +
                        "<html><h1>405 方法不被允许</h1></html>";
                out.write(errorResponse);
                out.flush();
            }
        } catch (IOException e) {
            System.out.println("处理请求异常：" + e.getMessage());
        } finally {
            try {
                // 关闭客户端连接
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}