public class BubbleSort {
    public static void main(String[] args) {
        // 测试数组（含重复元素、乱序）
        int[] arr = {64, 34, 25, 12, 22, 11, 90, 25};
        System.out.println("排序前数组：");
        printArray(arr);

        // 执行冒泡排序
        bubbleSort(arr);

        System.out.println("\n排序后数组：");
        printArray(arr);
    }

    // 冒泡排序核心方法
    private static void bubbleSort(int[] arr) {
        int n = arr.length;
        // 外层循环：控制排序轮数（最多n-1轮，因为最后一个元素无需比较）
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 标记本轮是否发生交换
            // 内层循环：每轮比较到“已排序部分”的前一个元素（优化：减少比较次数）
            for (int j = 0; j < n - 1 - i; j++) {
                // 相邻元素逆序，交换位置
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true; // 标记发生了交换
                }
            }
            // 本轮无交换，说明数组已有序，提前终止排序
            if (!swapped) {
                break;
            }
        }
    }

    // 辅助方法：打印数组
    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}