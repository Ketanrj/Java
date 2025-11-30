public class Sqrt {
    public static void main(String[] args) {
        int n = 10;
        System.out.print(sqrt3(n, 3));
    }

    // Time complexity : O(n)
    // Linear Search
    private static int sqrt(int n){
        for (int i = 2; i <= n; i++) {
            if(i*i == n){
                return i;
            }
        }
        return -1;
    }

    // Binary Search
    // Time complexity : 0(log n)
    private static int sqrt2(int n){
        int start = 2;
        int end = n-1;
        while(start <= end){
            int mid = start + (end -start) /2;
            if(mid*mid == n){
                return mid;
            }
            if(mid*mid > n){
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return -1;
    }

    private static double sqrt3(int n, int p){
        int start = 2;
        int end = n-1;
        while(start <= end){
            int mid = start + (end -start) /2;
            if(mid*mid == n){
                return mid;
            }
            if(mid*mid > n){
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        double root = start;
        double incr = 0.1;
        for (int i = 0; i < p; i++) {
            while(root*root <= n){
                root += incr;
            }
            root -= incr;
        }
        return root;
    }
}
