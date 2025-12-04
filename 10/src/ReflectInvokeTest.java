import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * 反射测试类：动态调用 BankAccount 的 deposit 方法
 */
public class ReflectInvokeTest {
    public static void main(String[] args) {
        try {
            // ==================== 步骤1：获取 BankAccount 的 Class 对象 ====================
            // 方式1：Class.forName("全类名")（推荐，解耦）
            Class<?> bankAccountClass = Class.forName("BankAccount"); // 若有包名需加包路径，如 com.test.BankAccount

            // 方式2：通过类名.class（编译期确定，耦合度高）
            // Class<?> bankAccountClass = BankAccount.class;

            // ==================== 步骤2：通过反射创建 BankAccount 对象 ====================
            // 1. 获取构造方法：参数为 String（账号）
            Constructor<?> constructor = bankAccountClass.getConstructor(String.class);
            // 2. 执行构造方法，创建对象（传入账号参数）
            Object accountObj = constructor.newInstance("622202123456789");

            // ==================== 步骤3：通过反射获取 deposit 方法 ====================
            // getMethod(方法名, 参数类型数组)：获取公共方法（public）
            // 注意：参数类型需与方法定义一致（deposit 方法参数是 double，对应 Double.TYPE）
            Method depositMethod = bankAccountClass.getMethod("deposit", Double.TYPE);

            // ==================== 步骤4：动态调用 deposit 方法 ====================
            System.out.println("===== 第一次反射调用 deposit 方法 =====");
            double depositAmount1 = 1000.50;
            // invoke(对象实例, 方法参数)：执行方法，无返回值则返回 null
            depositMethod.invoke(accountObj, depositAmount1);

            // 验证调用结果：反射调用 getBalance 方法获取余额
            Method getBalanceMethod = bankAccountClass.getMethod("getBalance");
            double balance1 = (double) getBalanceMethod.invoke(accountObj);
            System.out.println("反射验证余额：" + balance1 + " 元\n");

            // 再次调用 deposit 方法（测试多次调用）
            System.out.println("===== 第二次反射调用 deposit 方法 =====");
            double depositAmount2 = 2000.00;
            depositMethod.invoke(accountObj, depositAmount2);
            double balance2 = (double) getBalanceMethod.invoke(accountObj);
            System.out.println("反射验证余额：" + balance2 + " 元");

        } catch (Exception e) {
            // 捕获反射相关异常（ClassNotFoundException、NoSuchMethodException 等）
            e.printStackTrace();
        }
    }
}