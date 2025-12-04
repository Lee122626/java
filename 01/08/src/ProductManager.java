import java.util.ArrayList;
import java.util.List;

/**
 * 商品管理工具类：实现添加、查询商品的核心逻辑
 */
public class ProductManager {
    // 商品列表：用 List 存储，支持动态添加/查询
    private List<Product> productList;

    // 构造方法：初始化商品列表（创建 ProductManager 时自动创建空列表）
    public ProductManager() {
        this.productList = new ArrayList<>();
    }

    /**
     * 1. 添加商品：校验 ID 唯一，价格非负
     * @param product 要添加的商品对象
     * @return 添加成功返回 true，失败返回 false
     */
    public boolean addProduct(Product product) {
        // 校验商品对象非空
        if (product == null) {
            System.out.println("添加失败！商品信息不能为空");
            return false;
        }

        // 校验商品 ID 唯一：遍历列表，若已存在相同 ID 则拒绝添加
        String newProductId = product.getId();
        for (Product p : productList) {
            if (p.getId().equals(newProductId)) {
                System.out.println("添加失败！商品 ID：" + newProductId + " 已存在");
                return false;
            }
        }

        // 校验价格非负（已在 Product 构造方法中处理，此处可省略，双重保险）
        if (product.getPrice() < 0) {
            System.out.println("添加失败！商品价格不能为负数");
            return false;
        }

        // 所有校验通过，添加到列表
        productList.add(product);
        System.out.println("添加成功！商品信息：" + product);
        return true;
    }

    /**
     * 2. 按 ID 查询商品
     * @param id 要查询的商品 ID
     * @return 找到返回商品对象，未找到返回 null
     */
    public Product queryById(String id) {
        for (Product p : productList) {
            if (p.getId().equals(id)) {
                return p; // 找到匹配 ID，返回商品
            }
        }
        return null; // 遍历完未找到，返回 null
    }

    /**
     * 3. 按名称模糊查询商品（支持部分匹配，如输入"手机"查所有含"手机"的商品）
     * @param name 要查询的商品名称（部分关键字）
     * @return 匹配的商品列表（空列表表示无结果）
     */
    public List<Product> queryByName(String name) {
        List<Product> resultList = new ArrayList<>();
        for (Product p : productList) {
            // 忽略大小写匹配（如输入"苹果"和"苹果"、"APPLE"都能匹配）
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                resultList.add(p);
            }
        }
        return resultList;
    }

    /**
     * 4. 查询所有商品
     * @return 所有商品的列表（空列表表示无商品）
     */
    public List<Product> queryAll() {
        return productList;
    }
}