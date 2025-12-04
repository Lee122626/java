import java.util.List;
import java.util.Scanner;

/**
 * 测试类：程序入口，提供菜单交互
 */
public class ProductTest {
    public static void main(String[] args) {
        // 1. 创建商品管理器对象（核心业务逻辑）
        ProductManager productManager = new ProductManager();
        // 2. 创建 Scanner 对象，接收用户输入
        Scanner scanner = new Scanner(System.in);

        // 3. 菜单循环：持续运行，直到用户选择退出
        while (true) {
            System.out.println("\n===== 简单商品管理系统 =====");
            System.out.println("1. 添加商品");
            System.out.println("2. 按 ID 查询商品");
            System.out.println("3. 按名称模糊查询商品");
            System.out.println("4. 查询所有商品");
            System.out.println("5. 退出系统");
            System.out.print("请选择操作（1-5）：");

            // 校验输入是否为整数
            if (!scanner.hasNextInt()) {
                System.out.println("输入错误！请输入 1-5 之间的整数");
                scanner.next(); // 清空非法输入，避免死循环
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // 吸收换行符（避免 nextLine() 读取空字符串）

            // 根据用户选择执行对应操作
            switch (choice) {
                case 1:
                    // 执行添加商品
                    addProductAction(productManager, scanner);
                    break;
                case 2:
                    // 执行按 ID 查询
                    queryByIdAction(productManager, scanner);
                    break;
                case 3:
                    // 执行按名称查询
                    queryByNameAction(productManager, scanner);
                    break;
                case 4:
                    // 执行查询所有
                    queryAllAction(productManager);
                    break;
                case 5:
                    // 退出系统
                    System.out.println("感谢使用商品管理系统，再见！");
                    scanner.close();
                    return; // 结束程序
                default:
                    System.out.println("输入错误！请选择 1-5 之间的操作");
            }
        }
    }

    /**
     * 辅助方法：添加商品的交互逻辑（抽取出来，让 main 方法更简洁）
     */
    private static void addProductAction(ProductManager manager, Scanner scanner) {
        System.out.println("\n----- 添加商品 -----");
        System.out.print("请输入商品 ID：");
        String id = scanner.nextLine().trim(); // trim() 去除首尾空格

        System.out.print("请输入商品名称：");
        String name = scanner.nextLine().trim();

        System.out.print("请输入商品价格（元）：");
        // 校验价格是否为数字
        if (!scanner.hasNextDouble()) {
            System.out.println("添加失败！价格必须是数字（例如：99.9、100）");
            scanner.next(); // 清空非法输入
            return;
        }
        double price = scanner.nextDouble();

        // 创建商品对象，调用添加方法
        Product product = new Product(id, name, price);
        manager.addProduct(product);
    }

    /**
     * 辅助方法：按 ID 查询的交互逻辑
     */
    private static void queryByIdAction(ProductManager manager, Scanner scanner) {
        System.out.println("\n----- 按 ID 查询商品 -----");
        System.out.print("请输入要查询的商品 ID：");
        String id = scanner.nextLine().trim();

        Product product = manager.queryById(id);
        if (product != null) {
            System.out.println("查询成功！找到商品：");
            System.out.println(product);
        } else {
            System.out.println("查询失败！未找到 ID 为 " + id + " 的商品");
        }
    }

    /**
     * 辅助方法：按名称查询的交互逻辑
     */
    private static void queryByNameAction(ProductManager manager, Scanner scanner) {
        System.out.println("\n----- 按名称模糊查询商品 -----");
        System.out.print("请输入商品名称关键字（例如：手机）：");
        String name = scanner.nextLine().trim();

        List<Product> resultList = manager.queryByName(name);
        if (resultList.isEmpty()) {
            System.out.println("查询失败！未找到包含关键字 \"" + name + "\" 的商品");
        } else {
            System.out.println("查询成功！找到 " + resultList.size() + " 个商品：");
            for (Product p : resultList) {
                System.out.println(p);
            }
        }
    }

    /**
     * 辅助方法：查询所有商品的交互逻辑
     */
    private static void queryAllAction(ProductManager manager) {
        System.out.println("\n----- 所有商品 -----");
        List<Product> allProducts = manager.queryAll();

        if (allProducts.isEmpty()) {
            System.out.println("当前暂无商品数据");
        } else {
            System.out.println("共 " + allProducts.size() + " 个商品：");
            for (Product p : allProducts) {
                System.out.println(p);
            }
        }
    }
}