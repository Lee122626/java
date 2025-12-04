public enum UserRole {
    // 定义三个角色枚举常量，并绑定各自的权限描述
    ADMIN {
        @Override
        public String getPermissions() {
            return "管理员权限：增删改查所有数据、管理用户、配置系统";
        }
    },
    USER {
        @Override
        public String getPermissions() {
            return "普通用户权限：查看个人数据、修改个人信息、提交数据";
        }
    },
    GUEST {
        @Override
        public String getPermissions() {
            return "访客权限：仅查看公开数据，无修改/提交权限";
        }
    };

    // 抽象方法：每个角色必须实现自己的权限描述
    public abstract String getPermissions();

    // 主方法测试
    public static void main(String[] args) {
        // 遍历所有角色，输出权限信息
        for (UserRole role : UserRole.values()) {
            System.out.println("角色：" + role.name() + "\n权限：" + role.getPermissions() + "\n");
        }

        // 单独获取指定角色的权限
        UserRole adminRole = UserRole.ADMIN;
        System.out.println("指定角色权限：" + adminRole.getPermissions());
    }
}