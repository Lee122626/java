/**
 * 自定义异常：当输入负数时抛出
 */
public class NegativeNumberException extends Exception {
    // 1. 无参构造方法（调用父类无参构造）
    public NegativeNumberException() {
        super(); // 隐式调用，可省略
    }

    // 2. 带异常信息的构造方法（传入异常描述，调用父类带参构造）
    public NegativeNumberException(String message) {
        super(message); // 把异常信息传递给父类，便于后续打印
    }
}