public class searching {
    public static void main(String[] args) {
//        Search in range
        int[] ar = {1,8,7,4,5,6,9};
        int ans = srange(ar,4,3,6);
        System.out.println(ans);

        String[] arr = {"Ketan", "Jadhav", "BE", "IT"};
        int ans2 = srange(arr,"BE",0,4);
        System.out.println(ans2);
    }

    private static int srange(int[] ar,int target, int start, int end) {
        for (int i = start; i <= end ; i++) {
            if(ar[i] == target){
                return i;
            }
        }
        return -1;
    }


    private static int srange(String[] ar,String target, int start, int end) {
        for (int i = start; i <= end ; i++) {
            if(target.equals(ar[i])){
                return i;
            }
        }
        return -1;
    }


}
