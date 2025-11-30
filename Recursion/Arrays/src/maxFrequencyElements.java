import java.util.*;

class maxFrequencyElements {
    public static void main(String[] args) {
        int[] nums = {1,2,2,3,1,4};
//        int[] nums = {1,2,3,4,5};
        System.out.println(maxFrequencyElements1(nums));
    }

    public static int maxFrequencyElements1(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            //key -> value
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println(map);
        int maxFreq = 0;
        for(int value : map.values()){
            maxFreq = Math.max(value, maxFreq);
        }
        int total = 0;
        for (int value : map.values()){
            if(value == maxFreq){
                total += value;
            }
        }

        return Math.max(total, maxFreq);
    }
}