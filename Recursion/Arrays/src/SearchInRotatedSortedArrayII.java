public class SearchInRotatedSortedArrayII {
    public static void main(String[] args) {
        int[] nums = {6,0,1,2,4,5};
        System.out.println(SearchInRotatedSortedArray(nums, 1));
    }

    //Search with duplicate elements and return true or false
    public static boolean SearchInRotatedSortedArray(int[] nums, int target){
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] == target) return true;

            if (nums[start] == nums[mid] && nums[end] == nums[mid]) {
                start++;
                end--;
                continue;
            }
            //left half is sorted
            if (nums[start] <= nums[mid]) {
                if (nums[start] <= target && target <= nums[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
                //right half is sorted
            } else {
                if (target >= nums[mid] && target <= nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return false;
    }
}
