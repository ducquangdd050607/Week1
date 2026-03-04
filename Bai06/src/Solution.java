public class Solution {
    public boolean isPrime(int n) {
        if (n < 2) return false;
        else if (n < 4) return true;
        else {
            int i = 2;
            while (i <= n / i) {  // Không dùng i * i = n, vì có thể làm tràn số (nhớ đưa vào README)
                if (n % i == 0) return false;
                i++;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Các số âm và các số 0, 1 và 2
        int n1 = -5;
        System.out.println("isPrime(" + n1 + "): " + s.isPrime(n1)); // Kỳ vọng: false
        int n2 = 0;
        System.out.println("isPrime(" + n2 + "): " + s.isPrime(n2)); // Kỳ vọng: false
        int n3 = 1;
        System.out.println("isPrime(" + n3 + "): " + s.isPrime(n3)); // Kỳ vọng: false
        int n4 = 2;
        System.out.println("isPrime(" + n4 + "): " + s.isPrime(n4)); // Kỳ vọng: true

        // Test 1: Các hợp số
        int n5 = 10;
        System.out.println("isPrime(" + n5 + "): " + s.isPrime(n5)); // Kỳ vọng: false
        int n6 = 576;
        System.out.println("isPrime(" + n6 + "): " + s.isPrime(n6)); // Kỳ vọng: false
        int n7 = 2147483620;
        System.out.println("isPrime(" + n7 + "): " + s.isPrime(n7)); // Kỳ vọng: false

        // Test 2: Các số nguyên tố
        int n8 = 101;
        System.out.println("isPrime(" + n8 + "): " + s.isPrime(n8)); // Kỳ vọng: true
        int n9 = 1000000007;
        System.out.println("isPrime(" + n9 + "): " + s.isPrime(n9)); // Kỳ vọng: true
        int n10 = 2147483629;
        System.out.println("isPrime(" + n10 + "): " + s.isPrime(n10)); // Kỳ vọng: true
    }
}