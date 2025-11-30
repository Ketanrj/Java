//import java.util.*;
//
//public class Triangle {
//    public static void main(String[] args) {
//        List<List<Integer>> triangle = new ArrayList<>(
//                Arrays.asList(
//                        Arrays.asList(2),
//                        Arrays.asList(3,4),
//                        Arrays.asList(6,5,1)
//                ));
//
//        List<List<Integer>> triangle1 = new ArrayList<>(
//                Arrays.asList(
//                        Arrays.asList(-10)
//                ));
//
//        int res = minimumTotal(triangle);
//        System.out.println(res);
//    }
//
////    public static int minimumTotal(List<List<Integer>> triangle) {
////        int n = triangle.size() - 1;
////        int row = 0;
////        return solve(triangle, triangle.get(row), n);
////    }
//
////    private static int solve(List<List<Integer>> triangle, List<Integer> list, int n) {
////        int minPathsum = 0;
////        for (int i=0; i<list.size(); i++){
////            return solve(triangle, list.get(i), n) + solve(triangle, list.get(i+1))
////        }
////
////        return minPathsum;
////    }
//}
//
////public static int minimumTotal(List<List<Integer>> triangle) {
////    int sum = 0;
////    for (List<Integer> list: triangle){
////        int min = Integer.MAX_VALUE;
////        for (int i = 0; i< list.size(); i++){
////            min = Math.min(list.get(i), min);
////        }
////        //Add Sum
////        sum += min;
////    }
////    return sum;
////}