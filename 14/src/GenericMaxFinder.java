public class GenericMaxFinder {
    // 泛型方法：T 必须实现 Comparable 接口（保证可比较）
    public static <T extends Comparable<T>> T findMax(T[] array) {
        // 空数组校验
        if (array == null || array.length == 0) {
            return null;
        }
        // 初始化最大值为第一个元素
        T max = array[0];
        // 遍历数组找最大值
        for (T element : array) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        // 测试整型数组
        Integer[] intArr = {1, 5, 3, 9, 2};
        System.out.println("整型数组最大值：" + findMax(intArr));

        // 测试字符串数组（按字典序）
        String[] strArr = {"apple", "banana", "orange", "grape"};
        System.out.println("字符串数组最大值：" + findMax(strArr));

        // 测试浮点型数组
        Double[] doubleArr = {3.14, 1.59, 2.65, 9.81};
        System.out.println("浮点型数组最大值：" + findMax(doubleArr));
    }
}