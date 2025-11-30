

public class Main {
    public static void main(String[] args) {
//        System.out.println(fact(5));
//        System.out.println(sum(1342));
//        System.out.println(factorial(10));
//        System.out.println(CountZero(30240510));
          funmore(10);
//        System.out.println(Factorial(3));
    }

    public static void fun(int n){
        if(n == 0){
            return;
        }
        System.out.print(n+", ");
        fun(n-1);
    }

    public static void funrev(int n){
        if(n == 0) return;
        funrev(n-1);
        System.out.print(n+", ");
    }

    public static void funmore(int n){
        if(n == 0) return;
        System.out.print(n+", ");
        funmore(n-1);
        System.out.print(n+", ");
    }

    //TCS Number Series Question
    public static void funPattern(int n){
        System.out.print(n+" ");
        do {
            n = n-1;
            System.out.print(n+" ");
            n = n+2;
            System.out.print(n+" ");
        }while(n < 15);
   }

   public static int fact(int n){
        if(n == 1){
            return 1;
        }
        return n * fact(n-1);
   }


   public static int sum(int n){
        int sum = 0;
        while(n > 0){
            sum += n%10;
            n = n/10;
        }
        return sum;
   }

   //Iterative version of fibonacii
   public static int fibonacii(int n){
        if(n <= 1){
            return n;
        }
        int[] arr = new int[n+1];
        arr[0] = 0;
        arr[1] = 1;
       for (int i = 2; i <= n; i++) {
           arr[i] = arr[i-1] + arr[i-2];
       }
       return arr[n];
   }

   public static int Factorial(int n){
        int fact = 1;
       for (int i = n; i > 0; i--) {
           fact *= i;
       }
       return fact;
   }

   public static int CountZero(int n){
        return helper(n, 0);
   }

    private static int helper(int n, int c) {
        if(n == 0){
            return c;
        }
        int rem = n %10;
        if(rem == 0){
            return helper(n/10, c+1);
        }
        return helper(n/10, c);
    }

    //Leet-code question
    public static int numberOfSteps(int n){
        return count(n , 0);
    }

    private static int count(int n, int c) {
        if(n == 0){
            return c;
        }
        if(n%2 == 0){
            return count(n/2, c+1);
        }
        return count(n-1, c+1);
    }
}  