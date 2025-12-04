// 1. 抽象员工类：封装通用属性，定义抽象方法规范工资计算逻辑
abstract class Employee {
    private String empId;   // 员工编号
    private String name;    // 员工姓名

    public Employee(String empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    // 抽象方法：计算工资（子类必须实现，保证统一接口）
    public abstract double calculateSalary();

    // 通用方法：展示员工基础信息（代码复用）
    public void showBasicInfo() {
        System.out.println("员工编号：" + empId + "，姓名：" + name);
    }

    // getter方法（子类需获取属性时复用）
    public String getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }
}

// 2. 全职员工类：继承Employee，实现固定工资+绩效的计算逻辑
class FullTimeEmployee extends Employee {
    private double baseSalary;  // 基本工资
    private double performance; // 绩效奖金（如1000、2000）

    public FullTimeEmployee(String empId, String name, double baseSalary, double performance) {
        super(empId, name); // 复用父类构造方法初始化通用属性
        this.baseSalary = baseSalary;
        this.performance = performance;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + performance; // 全职工资=基本工资+绩效
    }

    // 重写展示方法，补充全职员工特有信息（多态体现）
    @Override
    public void showBasicInfo() {
        super.showBasicInfo(); // 复用父类基础信息展示逻辑
        System.out.println("员工类型：全职，基本工资：" + baseSalary + "，绩效奖金：" + performance);
        System.out.println("本月工资：" + calculateSalary());
        System.out.println("------------------------");
    }
}

// 3. 兼职员工类：继承Employee，实现按工时计算工资
class PartTimeEmployee extends Employee {
    private double hourlyWage; // 时薪
    private int workHours;     // 本月工时

    public PartTimeEmployee(String empId, String name, double hourlyWage, int workHours) {
        super(empId, name);
        this.hourlyWage = hourlyWage;
        this.workHours = workHours;
    }

    @Override
    public double calculateSalary() {
        return hourlyWage * workHours; // 兼职工资=时薪×工时
    }

    @Override
    public void showBasicInfo() {
        super.showBasicInfo();
        System.out.println("员工类型：兼职，时薪：" + hourlyWage + "，本月工时：" + workHours);
        System.out.println("本月工资：" + calculateSalary());
        System.out.println("------------------------");
    }
}

// 4. 管理人员类：继承全职员工，新增管理津贴（继承+扩展）
class Manager extends FullTimeEmployee {
    private double manageAllowance; // 管理津贴

    public Manager(String empId, String name, double baseSalary, double performance, double manageAllowance) {
        super(empId, name, baseSalary, performance); // 复用全职员工构造方法
        this.manageAllowance = manageAllowance;
    }

    // 重写工资计算，叠加管理津贴（多态+扩展）
    @Override
    public double calculateSalary() {
        return super.calculateSalary() + manageAllowance; // 经理工资=全职工资+管理津贴
    }

    @Override
    public void showBasicInfo() {
        super.showBasicInfo(); // 复用全职员工信息展示
        System.out.println("员工类型：管理人员，管理津贴：" + manageAllowance);
        System.out.println("本月工资（含津贴）：" + calculateSalary());
        System.out.println("------------------------");
    }
}

// 5. 工资管理系统：测试入口，体现多态与统一管理
public class SalaryManagerSystem {
    public static void main(String[] args) {
        // 多态：父类引用指向不同子类对象
        Employee emp1 = new FullTimeEmployee("001", "张三", 8000, 1500);
        Employee emp2 = new PartTimeEmployee("002", "李四", 50, 120);
        Employee emp3 = new Manager("003", "王五", 10000, 2000, 3000);

        // 统一管理：数组存储不同类型员工，遍历处理（代码复用）
        Employee[] employees = {emp1, emp2, emp3};
        showAllEmployeesInfo(employees);
        calculateTotalSalary(employees);
    }

    // 通用方法：展示所有员工信息（多态核心体现）
    public static void showAllEmployeesInfo(Employee[] employees) {
        System.out.println("===== 员工工资信息 =====");
        for (Employee emp : employees) {
            emp.showBasicInfo(); // 自动调用子类重写的方法
        }
    }

    // 通用方法：计算所有员工工资总和
    public static void calculateTotalSalary(Employee[] employees) {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateSalary(); // 自动调用子类工资计算逻辑
        }
        System.out.println("===== 本月工资总额 =====");
        System.out.println("所有员工工资总计：" + String.format("%.2f", total));
    }
}