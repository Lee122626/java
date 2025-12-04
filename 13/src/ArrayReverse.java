public class ArrayReverse {
    public static void main(String[] args) {
        // 1. 定义待逆序的整型数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // 2. 输出原数组
        System.out.print("原数组：");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // 3. 逆序输出（核心：从最后一个下标反向遍历）
        System.out.print("\n逆序输出：");
        // 数组最后一个元素下标为 arr.length - 1，遍历到下标0为止
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}