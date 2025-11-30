import java.util.Arrays;

//https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

//Brute force solution :
//class Solution {
//    public int[] searchRange(int[] nums, int target) {
//        for(int start = 0; start < nums.length; start ++){
//            if(target == nums[start]){
//                for(int end = nums.length - 1; end >=start; end--){
//                    if(target == nums[end]){
//                        return new int[]{start, end};
//                    }
//                }
//            }
//        }
//        return new int[]{-1,-1};
//    }
//}
class Solution {
    public static void main(String[] args) {
        int[] arr = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] result = searchRange(arr, target);
        System.out.println(Arrays.toString(result));
    }

    private static int[] searchRange(int[] nums, int target) {
        int[] ans = {-1,-1};
        int start = searchDirection(nums, target, true);
        int end = searchDirection(nums, target, false);

        ans[0] = start;
        ans[1] = end;

        return ans;
    }

   static int searchDirection(int[] nums, int target, boolean isStartIndex){
        int ans = -1;
        int start = 0;
        int end = nums.length - 1;
        while(start <= end){
            int mid = start + (end - start) /2;
            if(target < nums[mid]){
                end = mid - 1;
            }else if(target > nums[mid]){
                start = mid + 1;
            }
            else{
                ans = mid;
                if(isStartIndex){
                    end = mid -1;
                }else {
                    start = mid +1;
                }
            }
        }
        return ans;
    }
}
