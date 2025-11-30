public class Rotated_Sorted_Array {
    public static void main(String[] args) {
        int[] nums = {1,4,7,8,16,2,3};
       int target = 10;
       int result = Search_Rotated_Sorted_Array(nums, target);
       System.out.println(result);
        // System.out.println(findCount(nums));
    }

    static int findCount(int[] nums){
        int count = findPivot(nums);
        return count + 1;
    }

    static int Search_Rotated_Sorted_Array(int[] nums, int target){
        int start = 0;
        int pivot = findPivot(nums);
        int ans = search(nums, target, start, pivot);
        int end = nums.length -1;
        if( ans != -1){
            return ans;
        }else{
            return search(nums, target,pivot + 1, end);
        }

    }

    static int search(int[] nums, int target, int start, int end) {
        while(start <= end){
            int mid = (start + end) / 2;
            if(target == nums[mid]){
                return mid;
            }
            if(target > nums[mid]){
                start = mid +1;
            }
            if(target < nums[mid]){
                end = mid -1;
            }
        }
        return -1;
    }

    static int findPivot(int[] nums){
        int start = 0;
        int end = nums.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(mid < end && nums[mid] > nums[mid+1]){
                return mid;
            }
            if(mid > start && nums[mid] < nums[mid-1]){
                return mid-1;
            }
            if(nums[mid] <= nums[start]){
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return -1;
    }
}

