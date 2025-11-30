// https://leetcode.com/problems/find-in-mountain-array/description/

public class _1095 {
    public static void main(String[] args) {
        int[] ar = {1,2,3,4,5,3,1};
        int target = 3;
        int result = findInMountainArray(ar, target);
        System.out.println(result);
    }

    private static int findInMountainArray(int[] ar, int target) {
        int firstTry = bSearch1(ar,target);
        if (firstTry != -1) {
            return firstTry;
        } else {
            return bSearch2(ar, target); // Search in the descending part
        }
    }

    private static int findPeakElement(int[] ar){
        int start = 0;
        int end = ar.length - 1;
        while(start < end){
            int mid = (start + end)/2;
            if(ar[mid] > ar[mid + 1]){
                end = mid;
            }else{
                start = mid+1;
            }
        }
        return start;
    }

    private static int bSearch1(int[] ar, int target){
        int start = 0;
        int end = findPeakElement(ar);
        while(start <= end){
            int mid = (start + end) / 2;
            if(ar[mid] < target){
                start = mid +1;
            }if(ar[mid] > target){
                end = mid - 1;
            }if(ar[mid] == target){
                return mid;
            }
        }
        return -1;
    }

    private static int bSearch2(int[] ar, int target){
        int start = findPeakElement(ar) + 1;
        int end = ar.length -1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(ar[mid] > target){
                start = mid +1;
            }if(ar[mid] < target){
                end = mid - 1;
            }if(ar[mid] == target){
                return mid;
            }
        }
        return -1;
    }
}
