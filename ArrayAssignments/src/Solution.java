import java.util.*;

class Solution {
    public static void main(String[] args) {
//        int[] ar = {1,2,3,4};
//        System.out.println(Arrays.toString(runningSum(ar)));

        int[][] accounts = {
                {1,5},
                {7,3},
                {3,5}
        };

        System.out.println(sumOfArray(accounts));
    }

    static int sumOfArray(int[][] arr){
        int sum = 0;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                sum += arr[row][col];
            }
        }
        return sum;
    }

//    static int[] buildArray(int[] nums) {
//        int n = nums.length;
//        int[] ans = new int[n];
//        for (int i = 0; i < nums.length; i++) {
//            ans[i] = nums[nums[i]];
//        }
//        return ans;
//    }
//
//    static void sumOfnums() {
//        Scanner in = new Scanner(System.in);
//        String input;
//        int sum = 0;
//        while (true) {
//            input = in.next();
//            if (input.equals("x")) {
//                break;
//            }
//            sum += Integer.parseInt(input);
//        }
//        System.out.println(input);
//        System.out.println("Result: " + sum);
//        in.close();
//    }
//
//    static boolean isPrime(int n) {
//        if (n <= 1)
//            return false;
//        if (n == 2 || n == 3)
//            return true;
//        if (n % 2 == 0)
//            return false;
//        for (int c = 3; c * c <= n; c += 2) {
//            if (n % c == 0) {
//                return false;
//            }
//        }
//        return true;
//    }
//
//    static int[] allPrime(int n) {
//        List<Integer> primes = new ArrayList<>();
//        for (int i = 2; i <= n; i++) {
//            if (isPrime(i)) {
//                primes.add(i);
//            }
//        }
//        return primes.stream().mapToInt(Integer::intValue).toArray();
//    }

    // Input: nums = [1,2,3,4]
    //Output: [1,3,6,10]
    //Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
//    static int[] runningSum(int[] nums) {
//        int n = nums.length;
//        int[] sum = new int[n];
//        sum[0] = nums[0];
//        for (int i = 1; i < n; i++) {
//            sum[i] = sum[i-1] + nums[i];
//        }
//        return sum;
//    }

//    class Solution {
//        public int maximumWealth(int[][] accounts) {
//            int ans = Integer.MIN_VALUE;
//            for (int i = 0; i < accounts.length; i++) {
//                int sum = 0;
//                for (int j = 0; j < accounts[i].length; j++) {
//                    sum += accounts[i][j];
//                }
//                if(sum > ans)
//                    ans = sum;
//            }
//            return ans;
//        }
//    }


}