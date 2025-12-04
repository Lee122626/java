import java.lang.reflect.Field;
import java.lang.reflect.Method;

// 自定义测试类
class Student {
    // 不同访问权限的属性
    public String name;
    private int age;
    protected String gender;
    String id;

    // 构造方法
    public Student() {}

    // 不同访问权限的方法
    public void study() {
        System.out.println("学习中...");
    }

    private void sleep(int hour) {
        System.out.println("睡觉" + hour + "小时");
    }

    protected void eat() {
        System.out.println("吃饭中...");
    }

    void play() {
        System.out.println("玩耍中...");
    }
}

// 反射获取类信息的核心类
public class ReflectGetClassInfo {
    public static void main(String[] args) {
        // 1. 获取Class对象（三种方式任选其一，此处用类名.class）
        Class<?> clazz = Student.class;

        // 2. 获取类的基本信息
        System.out.println("===== 类的基本信息 =====");
        System.out.println("类名：" + clazz.getName()); // 全限定类名
        System.out.println("简单类名：" + clazz.getSimpleName());

        // 3. 获取所有属性（含public/private/protected/default）
        System.out.println("\n===== 类的所有属性 =====");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            // 获取属性修饰符、类型、名称
            System.out.println("修饰符：" + java.lang.reflect.Modifier.toString(field.getModifiers())
                    + " | 类型：" + field.getType().getSimpleName()
                    + " | 名称：" + field.getName());
        }

        // 4. 获取所有方法（含public/private/protected/default）
        System.out.println("\n===== 类的所有方法 =====");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            // 获取方法修饰符、返回值类型、名称
            System.out.print("修饰符：" + java.lang.reflect.Modifier.toString(method.getModifiers())
                    + " | 返回值：" + method.getReturnType().getSimpleName()
                    + " | 方法名：" + method.getName() + "(");
            // 获取方法参数
            Class<?>[] paramTypes = method.getParameterTypes();
            for (int i = 0; i < paramTypes.length; i++) {
                System.out.print(paramTypes[i].getSimpleName() + (i == paramTypes.length - 1 ? "" : ", "));
            }
            System.out.println(")");
        }
    }
}