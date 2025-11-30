public class FindMin {
    public static void main(String[] args) {
        int[] nums1 = {6,0,1,2,4,5};
        int[] nums = {3,4,5,1,2};
        System.out.println(findRotations(nums));
    }

    public static int findMin(int[] arr) {
        int s = 0;
        int e = arr.length - 1;
        int min = Integer.MAX_VALUE;
        while (s <= e){
            int m = (s+e) / 2;
            //left portion is sorted
            if(arr[s] <= arr[m]){
               if(arr[s] < min){
                   min = arr[s];
               }
                s = m + 1;
            }
            if(arr[m] <= arr[e]){
                if(arr[m] < min){
                    min = arr[m];
                }
                e = m -1;
            }
        }
        return min;
    }

    public static int findRotations(int[] arr) {
        int s = 0;
        int e = arr.length - 1;
        int index = 0;
        int min = Integer.MAX_VALUE;
        while (s <= e){
            int m = (s+e) / 2;
            //left portion is sorted
            if(arr[s] <= arr[m]){
                if(min > arr[s]){
                    index = s;
                    min = arr[s];
                }
                s = m + 1;
            }
            if(arr[m] <= arr[e]){
                if(min > arr[m]){
                    index = m;
                    min = arr[m];
                }
                e = m -1;
            }
        }
        return index;
    }
}
