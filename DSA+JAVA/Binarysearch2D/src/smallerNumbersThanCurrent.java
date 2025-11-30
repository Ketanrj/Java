import java.util.Arrays;

public class smallerNumbersThanCurrent {
    public static void main(String[] args) {
        int[] nums = {8,1,2,2,3};
        int[] result = smallerNumbersThanCurrent(nums);
        System.out.println(Arrays.toString(result));

    }
    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
        int ans = 0;
            for (int j = 1; j < nums.length; j++) {
                if(nums[i] != nums[j]){
                    if (nums[i] > nums[j]) {
                        ans++;
                    }
                }
            }
            arr[i] = ans;
        }
        return arr;
    }
}
