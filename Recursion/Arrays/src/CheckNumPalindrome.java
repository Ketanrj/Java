public class CheckNumPalindrome {
    public static void main(String[] args) {
        int n = 121;
        System.out.println(isPalindrome(n));
    }
        public static boolean isPalindrome(int x) {
            int num = 0;
            int ans = x;
            while(x > 0){
                num = num * 10 + x % 10;
                x = x / 10;
            }
            return num == ans;
        }
}
