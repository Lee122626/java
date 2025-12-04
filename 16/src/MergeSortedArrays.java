public class MergeSortedArrays {
    public static void main(String[] args) {
        // 定义两个有序整型数组（升序）
        int[] arr1 = {1, 3, 5, 7, 9};
        int[] arr2 = {2, 4, 6, 8, 10};

        // 合并数组
        int[] mergedArr = merge(arr1, arr2);

        // 输出结果
        System.out.print("合并后的有序数组：");
        for (int num : mergedArr) {
            System.out.print(num + " ");
        }
    }

    // 核心合并方法：双指针法
    private static int[] merge(int[] arr1, int[] arr2) {
        int len1 = arr1.length, len2 = arr2.length;
        int[] res = new int[len1 + len2];
        int i = 0, j = 0, k = 0; // i:arr1指针，j:arr2指针，k:结果数组指针

        // 双指针遍历，比较元素大小，存入较小值
        while (i < len1 && j < len2) {
            if (arr1[i] < arr2[j]) {
                res[k++] = arr1[i++];
            } else {
                res[k++] = arr2[j++];
            }
        }

        // 处理arr1剩余元素
        while (i < len1) {
            res[k++] = arr1[i++];
        }

        // 处理arr2剩余元素
        while (j < len2) {
            res[k++] = arr2[j++];
        }

        return res;
    }
}