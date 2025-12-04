/**
 * 银行账户类：封装账号、余额和核心操作（存款、取款、查余额）
 */
public class BankAccount {
    // 成员变量（账户属性）：用 private 修饰，确保数据安全（封装性）
    private String accountId; // 账号（唯一标识）
    private double balance;   // 余额（初始为 0.0）

    // 构造方法：创建账户时必须指定账号，余额默认 0
    public BankAccount(String accountId) {
        this.accountId = accountId;
        this.balance = 0.0; // 可省略，double 默认值为 0.0
    }

    // 重载构造方法：创建账户时指定账号和初始余额（可选，更灵活）
    public BankAccount(String accountId, double initialBalance) {
        this.accountId = accountId;
        // 初始余额必须为非负数，否则设为 0 并提示
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("初始余额不能为负数！已默认设为 0.0");
            this.balance = 0.0;
        }
    }

    // 存款方法：amount 为存款金额（必须 > 0）
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("存款成功！账号：%s，存款金额：%.2f 元，当前余额：%.2f 元%n",
                    accountId, amount, balance);
        } else {
            System.out.println("存款失败！存款金额必须大于 0 元");
        }
    }

    // 取款方法：amount 为取款金额（必须 > 0 且 ≤ 余额）
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("取款失败！取款金额必须大于 0 元");
            return;
        }
        if (amount > balance) {
            System.out.println("取款失败！余额不足");
            System.out.printf("当前余额：%.2f 元，申请取款：%.2f 元%n", balance, amount);
        } else {
            balance -= amount;
            System.out.printf("取款成功！账号：%s，取款金额：%.2f 元，当前余额：%.2f 元%n",
                    accountId, amount, balance);
        }
    }

    // 查看余额方法：返回当前余额，并打印提示
    public double checkBalance() {
        System.out.printf("账号：%s，当前余额：%.2f 元%n", accountId, balance);
        return balance; // 返回余额，方便后续使用（如赋值给变量）
    }

    // getter 方法：获取账号（可选，因 accountId 是 private，外部无法直接访问）
    public String getAccountId() {
        return accountId;
    }
}