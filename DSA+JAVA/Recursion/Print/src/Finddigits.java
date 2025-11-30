public class Finddigits {
    public static void main(String[] args) {
        int ans = fibonacii(6);
        System.out.println(ans);
        for (int i = 0; i < 8; i++) {
            System.out.print(fibonacii(i)+" ");
        }

    }

    private static int findSetBits(int n) {
        int count = 0;
        while(n>0){;
            if((n & 1) != 0){
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    private static int findBits(int n) {
        int count = 0;
        while(n > 0){
            n = n >> 1;
            count++;
        }
        return count;
    }

    private static int fibonacii(int n){
        if(n <= 0){
            return 0;
        } else if (n==1 || n==2) {
            return 1;
        }
        return fibonacii(n-1) + fibonacii(n-2)+ fibonacii(n-3);
    }
}
