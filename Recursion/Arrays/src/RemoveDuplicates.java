public class RemoveDuplicates {

    public static void main(String[] args) {
        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        int k = removeDuplicates(nums);
        for(int i= 0; i<k; i++){
            System.out.print(nums[i]);
        }

    }
        public static int removeDuplicates(int[] nums) {
        int k = 1;
        int n = nums.length;
        if(n == 1) return 1;
        for (int i = 1; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(nums[i] != nums[j] && nums[j] > nums[i]){
                    swap(nums, i, j);
                    k++;
                    break;
                }
            }
        }

        return k;
        }


        public static void swap (int[] nums, int i, int j){
            nums[i] = nums[j];
            nums[j] = 0;
        }
}
