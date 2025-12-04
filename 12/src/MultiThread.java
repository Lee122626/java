public class MultiThread {

    static class NumberThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("数字线程：" + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static class LetterThread extends Thread {
        @Override
        public void run() {
            for (char c = 'A'; c <= 'J'; c++) {
                System.out.println("字母线程：" + c);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread numThread = new NumberThread();
        Thread letterThread = new LetterThread();

        numThread.start();
        letterThread.start();

        try {
            numThread.join();
            letterThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("所有线程执行完毕！");
    }
}