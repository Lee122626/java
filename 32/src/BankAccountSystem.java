import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// 1. 银行账户实体类：封装属性，实现序列化支持持久化
class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L; // 序列化版本号，保证版本兼容
    private String accountId;   // 账户ID
    private String username;    // 用户名
    private double balance;     // 账户余额

    public BankAccount(String accountId, String username, double balance) {
        this.accountId = accountId;
        this.username = username;
        // 余额非负校验
        this.balance = balance >= 0 ? balance : 0;
    }

    // 存款方法（需线程安全，此处先封装逻辑）
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // 取款方法（需线程安全，此处先封装逻辑）
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // getter方法（用于查询、持久化、线程操作）
    public String getAccountId() { return accountId; }
    public String getUsername() { return username; }
    public double getBalance() { return balance; }

    @Override
    public String toString() {
        return "账户ID：" + accountId + " | 用户名：" + username + " | 余额：¥" + String.format("%.2f", balance);
    }
}

// 2. 银行账户管理系统核心类
public class BankAccountSystem {
    private static final String DATA_FILE = "bank_accounts.dat"; // 账户数据存储文件
    private HashMap<String, BankAccount> accountMap; // 存储账户，key=账户ID
    private Scanner scanner;

    // 初始化：加载文件数据，初始化集合
    public BankAccountSystem() {
        scanner = new Scanner(System.in);
        accountMap = loadAccountsFromFile();
        if (accountMap == null) {
            accountMap = new HashMap<>();
        }
    }

    // 功能1：创建账户
    public void createAccount() {
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        if (accountMap.containsKey(accountId)) {
            System.out.println("错误：该账户ID已存在，创建失败！");
            return;
        }
        System.out.print("请输入用户名：");
        String username = scanner.nextLine().trim();
        System.out.print("请输入初始余额：");
        double initBalance;
        try {
            initBalance = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("错误：余额需输入数字，创建失败！");
            return;
        }
        BankAccount newAccount = new BankAccount(accountId, username, initBalance);
        accountMap.put(accountId, newAccount);
        saveAccountsToFile(); // 持久化数据
        System.out.println("账户创建成功！" + newAccount);
    }

    // 功能2：存款（线程安全）
    public void depositToAccount() {
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount account = accountMap.get(accountId);
        if (account == null) {
            System.out.println("错误：未找到该账户！");
            return;
        }
        System.out.print("请输入存款金额：");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("错误：金额需输入数字，存款失败！");
            return;
        }
        // 同步块：以账户对象为锁，保证同一账户的并发操作安全
        synchronized (account) {
            account.deposit(amount);
            saveAccountsToFile(); // 存款后持久化
            System.out.println("存款成功！" + account);
        }
    }

    // 功能3：取款（线程安全）
    public void withdrawFromAccount() {
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount account = accountMap.get(accountId);
        if (account == null) {
            System.out.println("错误：未找到该账户！");
            return;
        }
        System.out.print("请输入取款金额：");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("错误：金额需输入数字，取款失败！");
            return;
        }
        // 同步块：保证同一账户的取款操作线程安全
        synchronized (account) {
            boolean success = account.withdraw(amount);
            if (success) {
                saveAccountsToFile(); // 取款后持久化
                System.out.println("取款成功！" + account);
            } else {
                System.out.println("取款失败！金额非法或余额不足。当前账户：" + account);
            }
        }
    }

    // 功能4：查询账户余额
    public void queryAccount() {
        System.out.print("请输入账户ID：");
        String accountId = scanner.nextLine().trim();
        BankAccount account = accountMap.get(accountId);
        if (account == null) {
            System.out.println("错误：未找到该账户！");
        } else {
            System.out.println("账户信息：" + account);
        }
    }

    // 辅助：多线程测试方法（模拟并发操作同一账户）
    public void testMultiThreadOperation(String accountId, int threadCount) {
        BankAccount account = accountMap.get(accountId);
        if (account == null) {
            System.out.println("错误：测试账户不存在！");
            return;
        }
        System.out.println("开始多线程测试：" + threadCount + "个线程并发存款100元到账户" + accountId);
        // 创建多个线程，每个线程存款100元
        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                synchronized (account) { // 同步块保证线程安全
                    account.deposit(100);
                    saveAccountsToFile();
                    System.out.println(Thread.currentThread().getName() + "存款100元，当前余额：¥" + String.format("%.2f", account.getBalance()));
                }
            }, "线程" + (i + 1)).start();
        }
    }

    // 数据持久化：保存账户到文件（序列化）
    private void saveAccountsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accountMap);
        } catch (IOException e) {
            System.out.println("保存账户数据失败：" + e.getMessage());
        }
    }

    // 数据加载：从文件读取账户（反序列化）
    @SuppressWarnings("unchecked")
    private HashMap<String, BankAccount> loadAccountsFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return new HashMap<>(); // 文件不存在返回空集合
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            return (HashMap<String, BankAccount>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("加载账户数据失败：" + e.getMessage());
            return null;
        }
    }

    // 系统菜单
    public void showMenu() {
        while (true) {
            System.out.println("\n===== 银行账户管理系统 =====");
            System.out.println("1. 创建账户");
            System.out.println("2. 存款");
            System.out.println("3. 取款");
            System.out.println("4. 查询账户");
            System.out.println("5. 多线程并发测试");
            System.out.println("6. 退出系统");
            System.out.print("请选择操作（1-6）：");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    createAccount();
                    break;
                case "2":
                    depositToAccount();
                    break;
                case "3":
                    withdrawFromAccount();
                    break;
                case "4":
                    queryAccount();
                    break;
                case "5":
                    System.out.print("请输入测试账户ID：");
                    String testId = scanner.nextLine().trim();
                    System.out.print("请输入并发线程数：");
                    int threadNum;
                    try {
                        threadNum = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("错误：线程数需输入数字！");
                        break;
                    }
                    testMultiThreadOperation(testId, threadNum);
                    break;
                case "6":
                    System.out.println("退出系统，数据已自动保存！");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("输入错误，请选择1-6的选项！");
            }
        }
    }

    // 主方法：启动系统
    public static void main(String[] args) {
        BankAccountSystem system = new BankAccountSystem();
        system.showMenu();
    }
}