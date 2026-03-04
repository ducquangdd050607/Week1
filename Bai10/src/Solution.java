public class Solution {
    public int secondLargest(int[] arr) {
        if (arr.length < 2) return -1;

        long lonnhat = Long.MIN_VALUE;
        long lonnhi = Long.MIN_VALUE;
        for (int i=0; i < arr.length; i++) {
            if (arr[i] > lonnhat) {
                lonnhi = lonnhat;
                lonnhat = arr[i];
            } else if (arr[i] < lonnhat && arr[i] > lonnhi) {
                lonnhi = arr[i];
            }
        }

        if (lonnhi == Long.MIN_VALUE) {
            return -1;
        }

        return (int) lonnhi;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Mảng bình thường
        int[] arr1 = {12, 35, 1, 10, 34, 1};
        System.out.println("secondLargest({12, 35, 1, 10, 34, 1}): " + s.secondLargest(arr1)); // Kỳ vọng: 34

        // Test 2: Mảng có phần tử trùng nhau (trùng max)
        int[] arr2 = {10, 5, 10};
        System.out.println("secondLargest({10, 5, 10}): " + s.secondLargest(arr2)); // Kỳ vọng: 5 (10 là nhất, 5 là nhì)

        // Test 3: Mảng không có số lớn thứ 2 (tất cả bằng nhau)
        int[] arr3 = {10, 10, 10};
        System.out.println("secondLargest({10, 10, 10}): " + s.secondLargest(arr3)); // Kỳ vọng: -1

        // Test 4: Mảng số âm
        int[] arr4 = {-10, -20, -5};
        System.out.println("secondLargest({-10, -20, -5}): " + s.secondLargest(arr4)); // Kỳ vọng: -10 (Lớn nhất -5, nhì -10)

        // Test 5: Mảng ít phần tử
        int[] arr5 = {10};
        System.out.println("secondLargest({10}): " + s.secondLargest(arr5)); // Kỳ vọng: -1
    }
}