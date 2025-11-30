public class Factors {
    public static void main(String[] args) {
        int n = 20;
//        for (int i = 1; i <= n; i++) {
//            if(n % i == 0){
//                System.out.print(i+" ");
//            }
//        }
        for (int j = 1; j <= Math.sqrt(n); j++) {
            if(n % j == 0){
                System.out.print(j +" "+ n/j + " ");
            }
        }
    }
}
