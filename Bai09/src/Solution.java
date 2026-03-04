public class Solution {
    public int sumOfDigits(int n) {
        int tong = 0;
        while (n != 0) {
            tong = tong + n%10;
            n = n/10;
        }
        if (tong < 0) return -tong;
        return tong;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Số dương
        int a1 = 123;
        System.out.println("sumOfDigits(" + a1 + "): " + s.sumOfDigits(a1)); // Kỳ vọng: 6
        int a8 = 1234321;
        System.out.println("sumOfDigits(" + a8 + "): " + s.sumOfDigits(a8)); // Kỳ vọng: 16
        int a5 = 2147483647;
        System.out.println("sumOfDigits(" + a5 + "): " + s.sumOfDigits(a5)); // Kỳ vọng: 46

        // Test 2: Số âm
        int a2 = -212;
        System.out.println("sumOfDigits(" + a2 + "): " + s.sumOfDigits(a2)); // Kỳ vọng: 5
        int a6 = -2147483648;
        System.out.println("sumOfDigits(" + a6 + "): " + s.sumOfDigits(a6)); // Kỳ vọng: 47

        // Test 3: Số có chữ số tận cùng nhiều số 0
        int a3 = 120;
        System.out.println("sumOfDigits(" + a3 + "): " + s.sumOfDigits(a3)); // Kỳ vọng: 3
        int a7 = 3056000;
        System.out.println("sumOfDigits(" + a7 + "): " + s.sumOfDigits(a7)); // Kỳ vọng: 14
        int a4 = 0;
        System.out.println("sumOfDigits(" + a4 + "): " + s.sumOfDigits(a4)); // Kỳ vọng: 0
    }
}