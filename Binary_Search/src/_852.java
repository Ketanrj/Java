public class _852 {
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,12,1};
        int result = peakIndexInMountainArray(arr);
        System.out.println(result);
    }

    private static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while(start < end){
            int mid = (start + end) /2;
            if(arr[mid] > arr[mid+1]){
                end = mid;
            }else{
                start = mid +1;
            }
        }
        return start;
    }
}
