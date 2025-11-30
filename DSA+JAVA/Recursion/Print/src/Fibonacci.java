public class Fibonacci {
    public static void main(String[] args) {
        int result = fibo(8);
        for (int i = 0; i < 10; i++) {
            System.out.println(fibo(i));
        }
        System.out.println(result);
    }

    private static int fibonaciformula(int n) {
        return (int)(Math.pow(((1 + Math.sqrt(5))/ 2),n) / Math.sqrt(5));
    }

    private static int fibo(int n){
        if(n < 2){
            return n;
        }
        return fibo(n-1) + fibo(n-2);
    }
}
