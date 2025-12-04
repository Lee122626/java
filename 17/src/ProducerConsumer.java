public class ProducerConsumer {
    // 共享缓冲区（仓库），容量为1
    private static int buffer = -1;
    // 锁对象（保证线程安全）
    private static final Object lock = new Object();

    // 生产者线程：生产数据存入缓冲区
    static class Producer extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) { // 生产5个数据
                synchronized (lock) {
                    // 缓冲区满，等待消费者消费
                    while (buffer != -1) {
                        try {
                            lock.wait(); // 释放锁，进入等待状态
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    // 生产数据
                    buffer = i;
                    System.out.println("生产者生产：" + buffer);
                    lock.notify(); // 唤醒消费者线程
                }
                // 模拟生产耗时
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 消费者线程：从缓冲区取数据
    static class Consumer extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) { // 消费5个数据
                synchronized (lock) {
                    // 缓冲区空，等待生产者生产
                    while (buffer == -1) {
                        try {
                            lock.wait(); // 释放锁，进入等待状态
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    // 消费数据
                    System.out.println("消费者消费：" + buffer);
                    buffer = -1; // 清空缓冲区
                    lock.notify(); // 唤醒生产者线程
                }
                // 模拟消费耗时
                try {
                    Thread.sleep(800);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        // 创建并启动线程
        Producer producer = new Producer();
        Consumer consumer = new Consumer();
        producer.start();
        consumer.start();
    }
}