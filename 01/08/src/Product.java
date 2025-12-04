/**
 * 商品实体类：封装商品的 ID、名称、价格
 */
public class Product {
    // 私有属性：外部无法直接修改，通过 getter 方法访问
    private String id;     // 商品 ID（唯一）
    private String name;   // 商品名称
    private double price;  // 商品价格

    // 构造方法：创建商品对象时初始化属性
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        // 价格校验：不能为负数，否则设为 0
        this.price = price >= 0 ? price : 0;
    }

    // getter 方法：外部获取商品属性（必须有，因属性是 private）
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // 重写 toString 方法：打印商品对象时显示友好格式（默认打印内存地址，需重写）
    @Override
    public String toString() {
        return String.format("商品 ID：%s\t商品名称：%s\t商品价格：%.2f 元", id, name, price);
    }
}
