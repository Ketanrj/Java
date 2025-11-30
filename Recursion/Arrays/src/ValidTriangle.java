import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ValidTriangle {

    static List<List<Integer>> result = new ArrayList<>();
    public static void main(String[] args) {
        int[] nums = {2,2,3,4};
        System.out.println(triangleNumber(nums));
//        System.out.println(result);
    }

    public static void solve(HashMap<Integer, Integer> mp, List<Integer> temp){
        if(temp.size() == 3){
            result.add(new ArrayList<>(temp));
            return;
        }

        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
            int key = entry.getKey();
            int value = entry.getValue();
            if(value == 0){
                continue;
            }

            temp.add(key);
            mp.put(key, value-1);

            solve(mp, temp);

            temp.remove(temp.size() - 1);
            mp.put(key,value+1);
        }
    }

    public static List<List<Integer>> triangleNumber(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int num : nums){
            mp.put(num, mp.getOrDefault(num, 0) +1);
        }
        System.out.println(mp);

        List<Integer> temp = new ArrayList<>();
        solve(mp, temp);

        return result;
    }
}
