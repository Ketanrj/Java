public class TwoDistintint {
    public static void main(String[] args) {
        int n = 60000;
        double ans =  n /  1.5;
        System.out.println(ans);
        int num1 = (int) ans;
        int num2 = n - num1;
        System.out.println(num1+" "+num2);
    }
}
