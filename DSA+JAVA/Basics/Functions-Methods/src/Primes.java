public class Primes {
    public static void main(String[] args) {
        lprimes(30);
    }
    static void lprimes(int num){
        for(int i = 2; i<=num;i++){
            if(fPrime(i)){
                System.out.println(i+ "");
            }
        }
        System.out.println();
    }

    public static boolean fPrime(int k) {
        if(k <= 1)
            return false;
        if(k == 2 || k == 3)
            return true;
        for(int i=2; i*i <= k;i++){
            if(k % i == 0){
                return false;
            }
        }
        return true;
    }
}
