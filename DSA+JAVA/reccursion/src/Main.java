//import java.util.Arrays;
//
//public class Main {
//    public static void main(String[] args) {
////        int[] nums = {0,1,2,3,4};
////        int[] index = {0,1,2,2,1};
////        int[] ans = createTargetArray(nums, index);
////        System.out.println(Arrays.toString(ans));
//          //print 1 to n
////          System.out.print(sum(5));
////         String name = reverString("ketan");
//        System.out.println(name);
//    }
//
////        public static int[] createTargetArray(int[] nums, int[] index) {
////            int n = nums.length;
////            int[] result = new int[n];
////            for (int i = 0; i < nums.length; i++) {
////                // Shift elements to the right from index[i]
////                for (int j = nums.length - 1; j > index[i]; j--) {
////                    result[j] = result[j - 1]; // Shift right
////                }
////                // Insert nums[i] at the correct index
////                result[index[i]] = nums[i];
////            }
////            return result;
////        }
//
//        public static int print(int n) {
//            if (n <= 1) {
//                return n;
//            } else {
//                System.out.print(n+" ");
//                n = n-1;
//                return print(n);
//            }
//        }
//
//        public static int sum(int n) {
//            if (n <= 1) {
//                return n;
//            } else {
//                int sum = 0;
//                return sum = n + sum(n-1);
//            }
//        }
//
////        public static void reverseString(String s){
////        String temp = new String("");
////        int n = s.length();
////            for (int i = n-1; i >=0; i--) {
////            temp += s.charAt(i);
////            }
////            System.out.println(temp);
////        }
//
////        public static String reverString(String s){
////        String temp = null;
////        if(s.isEmpty()){
////            return temp;
////        }
////        temp += s.charAt(4);
////        return reverString(s);
////        }
//
//        public static String reverseString(String s){
//        if(s.isEmpty()){
//            return s;
//        }
//            return reverseString(s.substring(1)) + s.charAt(0);
//        }
//}
