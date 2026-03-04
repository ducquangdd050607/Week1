public class Solution {
    public int reverse(int n) {
        int a = 0, max = Integer.MAX_VALUE, min = Integer.MIN_VALUE;
        while (n != 0) {
            int chuso = n % 10;
            n = n / 10;
            // Kiểm tra tràn số
            if ((a > max / 10) || (a == max / 10 && chuso > 7)) return 0;
            if ((a < min / 10) || (a == min / 10 && chuso < -8)) return 0;
            a = a * 10 + chuso;
        }
        return a;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Số dương
        int a1 = 123;
        System.out.println("reverse(" + a1 + "): " + s.reverse(a1)); // Kỳ vọng: 321

        // Test 2: Số âm
        int a2 = -214;
        System.out.println("reverse(" + a2 + "): " + s.reverse(a2)); // Kỳ vọng: -412

        // Test 3: Số có chữ số tận cùng nhiều số 0
        int a3 = 120;
        System.out.println("reverse(" + a3 + "): " + s.reverse(a3)); // Kỳ vọng: 21
        int a7 = 3056000;
        System.out.println("reverse(" + a7 + "): " + s.reverse(a7)); // Kỳ vọng: 6503
        int a4 = 0;
        System.out.println("reverse(" + a4 + "): " + s.reverse(a4)); // Kỳ vọng: 0

        // Test 4: Tràn số
        int a5 = 1534236469;
        System.out.println("reverse(" + a5 + "): " + s.reverse(a5)); // Kỳ vọng: 0
        int a6 = -1534236469;
        System.out.println("reverse(" + a6 + "): " + s.reverse(a6)); // Kỳ vọng: 0
    }
}