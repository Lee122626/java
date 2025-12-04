import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 使用线程池提交多个任务
public class ThreadPoolDemo {
    public static void main(String[] args) {
        // 1. 创建固定大小的线程池（核心线程数=3）
        ExecutorService threadPool = Executors.newFixedThreadPool(3);

        // 2. 提交5个任务到线程池（线程池会复用3个线程处理5个任务）
        for (int i = 1; i <= 5; i++) {
            int taskId = i; // 匿名内部类访问局部变量需final/effectively final
            // 提交任务（Runnable接口实现）
            threadPool.submit(() -> {
                // 任务逻辑：打印线程名称+任务ID，模拟耗时操作
                System.out.println("线程 " + Thread.currentThread().getName()
                        + " 执行任务" + taskId + "，开始处理...");
                try {
                    Thread.sleep(1000); // 模拟任务耗时1秒
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("任务" + taskId + "被中断");
                }
                System.out.println("线程 " + Thread.currentThread().getName()
                        + " 完成任务" + taskId);
            });
        }

        // 3. 关闭线程池（先停止接收新任务，再等待已提交任务执行完成）
        threadPool.shutdown();
        System.out.println("所有任务已提交，线程池开始处理...");
    }
}