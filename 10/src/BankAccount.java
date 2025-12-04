/**
 * 基础银行账户类：包含 deposit 存款方法
 */
public class BankAccount {
    // 私有属性：账号、余额
    private String accountId;
    private double balance;

    // 构造方法：初始化账号，余额默认0
    public BankAccount(String accountId) {
        this.accountId = accountId;
        this.balance = 0.0;
    }

    /**
     * 存款方法
     * @param amount 存款金额（必须>0）
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("存款失败！金额必须大于0");
            return;
        }
        this.balance += amount;
        System.out.printf("存款成功！账号：%s，存款金额：%.2f 元，当前余额：%.2f 元%n",
                accountId, amount, balance);
    }

    // 辅助方法：获取余额（用于验证反射调用结果）
    public double getBalance() {
        return balance;
    }

    // 获取账号
    public String getAccountId() {
        return accountId;
    }
}
