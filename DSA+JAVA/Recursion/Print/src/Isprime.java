public class Isprime {
    public static void main(String[] args) {
//        System.out.println(isPrime(67));
        int n = 144;
//        for (int i = 0; i <= n; i++) {
//            if(isPrime(i)){
//                System.out.println(i);
//            }
//        }
        System.out.println(isPrime(n));
    }

    private static boolean isPrime(int n) {
        if(n <= 1){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0){
                return false;
            }
        }
        return true;
    }


}