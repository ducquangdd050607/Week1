public class Solution {
    public int gcd(int a, int b) {
        if (a < 0) a = -a;
        if (b < 0) b = -b;

        while (b != 0) {
            int trunggian = b;
            b = a % b;
            a = trunggian;
        }
        return a;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Hai số dương bình thường
        int a1 = 12, b1 = 18;
        System.out.println("GCD(" + a1 + ", " + b1 + ") = " + s.gcd(a1, b1)); // Kỳ vọng: 6

        // Test 2: Số nguyên tố
        int a2 = 13, b2 = 7;
        System.out.println("GCD(" + a2 + ", " + b2 + ") = " + s.gcd(a2, b2)); // Kỳ vọng: 1

        // Test 3: Một số là 0
        int a3 = 0, b3 = 56;
        System.out.println("GCD(" + a3 + ", " + b3 + ") = " + s.gcd(a3, b3)); // Kỳ vọng: 56

        // Test 4: Số âm
        int a4 = -21, b4 = 30;
        System.out.println("GCD(" + a4 + ", " + b4 + ") = " + s.gcd(a4, b4)); // Kỳ vọng: 3

        // Test 5: Hai số bằng nhau
        int a5 = 200, b5 = 200;
        System.out.println("GCD(" + a5 + ", " + b5 + ") = " + s.gcd(a5, b5)); // Kỳ vọng: 200

        // Test 6: Hai số nguyên tố cùng nhau
        int a6 = 25, b6 = 6;
        System.out.println("GCD(" + a6 + ", " + b6 + ") = " + s.gcd(a6, b6)); // Kỳ vọng: 1
    }
}