public class Basic_rec {
    public static void main(String[] args) {
//        printn1(7);
        print1n(8);
    }

    private static void printn1(int n) {
        if(n == 1){
            System.out.print(n);
        }
        else{
            System.out.print(n+" ");
            printn1(n-1);
        }
    }

    private static void print1n(int n) {
        if(n==1){
            System.out.print(n+" ");
        }else{
            print1n(n-1);
            System.out.print(n+" ");
        }
    }
}
