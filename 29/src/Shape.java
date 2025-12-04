// 1. 定义Shape接口（规范图形核心功能）
public interface Shape {
    double calculateArea();    // 计算面积
    double calculatePerimeter();// 计算周长
    String getShapeName();     // 获取图形名称
    void displayInfo();        // 显示图形完整信息
}

// 2. 实现圆形类
class Circle implements Shape {
    private static final double PI = Math.PI;
    private double radius; // 半径

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * PI * radius;
    }

    @Override
    public String getShapeName() {
        return "圆形";
    }

    @Override
    public void displayInfo() {
        System.out.println("【" + getShapeName() + "】");
        System.out.println("半径：" + radius);
        System.out.println("面积：" + String.format("%.2f", calculateArea()));
        System.out.println("周长：" + String.format("%.2f", calculatePerimeter()));
        System.out.println("------------------------");
    }
}

// 3. 实现矩形类
class Rectangle implements Shape {
    private double width;  // 宽
    private double height; // 高

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String getShapeName() {
        return "矩形";
    }

    @Override
    public void displayInfo() {
        System.out.println("【" + getShapeName() + "】");
        System.out.println("宽：" + width + "，高：" + height);
        System.out.println("面积：" + String.format("%.2f", calculateArea()));
        System.out.println("周长：" + String.format("%.2f", calculatePerimeter()));
        System.out.println("------------------------");
    }
}

// 4. 实现三角形类（海伦公式计算面积，需满足三角形三边关系）
class Triangle implements Shape {
    private double sideA; // 边1
    private double sideB; // 边2
    private double sideC; // 边3

    public Triangle(double sideA, double sideB, double sideC) {
        // 校验三角形三边关系，不满足则抛出异常
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("输入的三边无法构成三角形！");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // 校验三角形三边关系：任意两边之和大于第三边
    private boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    @Override
    public double calculateArea() {
        // 海伦公式：面积=√[s(s-a)(s-b)(s-c)]，s=(a+b+c)/2
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public String getShapeName() {
        return "三角形";
    }

    @Override
    public void displayInfo() {
        System.out.println("【" + getShapeName() + "】");
        System.out.println("三边：" + sideA + "、" + sideB + "、" + sideC);
        System.out.println("面积：" + String.format("%.2f", calculateArea()));
        System.out.println("周长：" + String.format("%.2f", calculatePerimeter()));
        System.out.println("------------------------");
    }
}

// 5. 图形管理类（测试入口，体现接口多态）
class ShapeManager {
    public static void main(String[] args) {
        // 利用接口多态，统一用Shape类型接收不同图形对象
        Shape circle = new Circle(5);          // 半径5的圆形
        Shape rectangle = new Rectangle(4, 6); // 宽4高6的矩形
        Shape triangle = new Triangle(3, 4, 5);// 三边3、4、5的直角三角形

        // 统一调用接口方法，无需关注具体图形类型
        displayShapeInfo(circle);
        displayShapeInfo(rectangle);
        displayShapeInfo(triangle);

        // 批量管理图形（代码复用）
        Shape[] shapes = {circle, rectangle, triangle};
        calculateTotalArea(shapes);
    }

    // 通用方法：展示任意图形的信息（代码复用核心）
    public static void displayShapeInfo(Shape shape) {
        shape.displayInfo();
    }

    // 通用方法：计算一组图形的总面积（接口多态的体现）
    public static void calculateTotalArea(Shape[] shapes) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }
        System.out.println("所有图形总面积：" + String.format("%.2f", totalArea));
    }
}