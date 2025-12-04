import java.util.Scanner;

/**
 * 测试类：创建银行账户对象，调用存款、取款、查余额方法
 */
public class BankTest {
    public static void main(String[] args) {
        // 1. 创建 Scanner 对象，用于接收用户输入
        Scanner scanner = new Scanner(System.in);

        // 2. 引导用户创建账户
        System.out.print("请输入您的银行账号（例如：622202123456789）：");
        String accountId = scanner.next();

        System.out.print("是否需要设置初始余额？（1-是，0-否）：");
        int choice = scanner.nextInt();
        BankAccount account; // 声明账户对象

        // 根据用户选择创建账户
        if (choice == 1) {
            System.out.print("请输入初始余额（元）：");
            double initialBalance = scanner.nextDouble();
            account = new BankAccount(accountId, initialBalance); // 调用重载构造方法
        } else {
            account = new BankAccount(accountId); // 调用默认构造方法（余额 0）
        }

        // 3. 提供菜单式操作（循环执行，直到用户选择退出）
        while (true) {
            System.out.println("\n===== 银行账户管理系统 =====");
            System.out.println("1. 存款");
            System.out.println("2. 取款");
            System.out.println("3. 查看余额");
            System.out.println("4. 退出系统");
            System.out.print("请选择操作（1-4）：");
            int operation = scanner.nextInt();

            // 根据用户选择执行对应操作
            switch (operation) {
                case 1:
                    System.out.print("请输入存款金额（元）：");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount); // 调用存款方法
                    break;
                case 2:
                    System.out.print("请输入取款金额（元）：");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount); // 调用取款方法
                    break;
                case 3:
                    account.checkBalance(); // 调用查余额方法
                    break;
                case 4:
                    System.out.println("感谢使用银行账户管理系统，再见！");
                    scanner.close();
                    return; // 退出程序
                default:
                    System.out.println("输入错误！请选择 1-4 之间的操作");
            }
        }
    }
}