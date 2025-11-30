public class recursion {
    public static void main(String[] args) {
//        System.out.println(fibo(6));
        System.out.println(fact(5));
    }

    private static int fact(int n) {
        if(n == 0 || n == 1){
            return 1;
        }
        return (fact(n-1)* n);
    }

    private static int fibo(int n) {
        if(n < 2){
            return n;
        }
        return fibo(n-1) + fibo(n-2);
    }


}
