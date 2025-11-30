public class FindnthRoot {
    public static void main(String[] args) {
        int n = 1;
        int m = 45;
        int ans = nthRoot(n, m);
        System.out.println(ans);

    }
    public static int nthRoot(int n, int m){
        if(m == 0) return 0;
        int start = 1;
        int end = 30;
        int ans = 1;
        while(start <= end){
            int mid = (start + end) / 2;
            ans = 1;
            for(int i=0; i<n; i++){
                ans *= mid;
            }
            if(ans == m){
                return mid;
            }
            if(ans <= m){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
