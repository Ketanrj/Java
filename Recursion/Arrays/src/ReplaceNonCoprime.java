import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class ReplaceNonCoprime {
    public static void main(String[] args) {
        int[] arr = {6,4,3,2,7,6};
        System.out.println(replaceNonCoprimes(arr));
//        System.out.println(findGCD(6,2));
    }


    public static List<Integer> replaceNonCoprimes(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        for (int num : nums) {
            while(!stack.isEmpty()){
                int prev = stack.peek();
                int gcd = findGCD(num, prev);
                if(gcd == 1) break;
                stack.pop();
                int lcm =  num * prev / gcd;
                num = lcm;
            }
            stack.push(num);
        }
        while (!stack.isEmpty()){
            ans.addFirst(stack.pop());
        }
        return ans;
    }

        private static int findGCD ( int a, int b){
            if (b == 0) {
                return a;
            }
            return findGCD(b, a % b);
        }



//    public static List<Integer> replaceNonCoprimes(int[] nums) {
//        List<Integer> ans = new ArrayList<>();
//        for (int num : nums) {
//            while (!ans.isEmpty()) {
//                int prev = ans.getLast();
//                int gcd = findGCD(prev, num);
//                if (gcd == 1) {
//                    break;
//                }
//                ans.removeLast();
//                int lcm = prev / gcd * num;
//                num = lcm;
//            }
//            ans.add(num);
//        }
//        return ans;
//    }
}

