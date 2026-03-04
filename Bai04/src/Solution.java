public class Solution {
    public long fibonacci(long n) {
        if (n < 0) return -1;
        if (n == 0) return 0;
        if (n == 1) return 1;

        long a = 0, b = 1, c = 0;
        for (long i = 2; i <= n; i++) {
            // Lấy giá trị lớn nhất của hàm long bằng hàm MAX_VALUE
            long m = Long.MAX_VALUE;
            if (m - a < b) return m;
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Số âm
        System.out.println("F(-5) = " + s.fibonacci(-5)); // Kỳ vọng: -1

        // Test 2: Các số mà kiểu long chứa được
        System.out.println("F(0) = " + s.fibonacci(0)); // Kỳ vọng: 0
        System.out.println("F(1) = " + s.fibonacci(1)); // Kỳ vọng: 1
        System.out.println("F(10) = " + s.fibonacci(10)); // Kỳ vọng: 55
        System.out.println("F(50) = " + s.fibonacci(50)); // Kỳ vọng: 12586269025
        System.out.println("F(92) = " + s.fibonacci(92)); // Kỳ vọng: 7540113804746346429

        // Test 3: Các số bị tràn kiểu long
        System.out.println("F(93) = " + s.fibonacci(93)); // Kỳ vọng: 9223372036854775807 (Giá trị của Long.MAX_VALUE)
        System.out.println("F(100) = " + s.fibonacci(100)); // Kỳ vọng: 9223372036854775807 (Giá trị của Long.MAX_VALUE)
    }
}

