public class Solution {
    public boolean isPalindrome(int n) {
        if (n < 0) return false;
        int a = 0, m = n;
        while (m != 0) {
            int chuso = m % 10;
            m = m / 10;
            // Nếu tràn số thì tức là nó k đối xứng, vì nếu đối xứng thì tràn số ngay lúc nhập a rồi, nên không cần xét tràn số
            a = a * 10 + chuso;
        }
        return a == n;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // Thử 1 vài giá trị để kiểm thử
        // Test 1: Số dương
        int a1 = 123;
        System.out.println("isPalindrome(" + a1 + "): " + s.isPalindrome(a1)); // Kỳ vọng: false
        int a8 = 1234321;
        System.out.println("isPalindrome(" + a8 + "): " + s.isPalindrome(a8)); // Kỳ vọng: true

        // Test 2: Số âm
        int a2 = -212;
        System.out.println("isPalindrome(" + a2 + "): " + s.isPalindrome(a2)); // Kỳ vọng: false

        // Test 3: Số có chữ số tận cùng nhiều số 0
        int a3 = 120;
        System.out.println("isPalindrome(" + a3 + "): " + s.isPalindrome(a3)); // Kỳ vọng: false
        int a7 = 3056000;
        System.out.println("isPalindrome(" + a7 + "): " + s.isPalindrome(a7)); // Kỳ vọng: false
        int a4 = 0;
        System.out.println("isPalindrome(" + a4 + "): " + s.isPalindrome(a4)); // Kỳ vọng: true

        // Test 4: Tràn số
        int a5 = 1534236469;
        System.out.println("isPalindrome(" + a5 + "): " + s.isPalindrome(a5)); // Kỳ vọng: false
        int a6 = -1534236469;
        System.out.println("isPalindrome(" + a6 + "): " + s.isPalindrome(a6)); // Kỳ vọng: false
    }
}