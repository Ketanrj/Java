//import java.util.Arrays;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Enter N and M:");
//        int N, M;
//        Scanner in = new Scanner(System.in);
//        N = in.nextInt();
//        M = in.nextInt();
//        int[][] matrix = new int[N][M];
//        for (int i= 0;i < N; i++){
//            for (int j = 0; j < M; j++) {
//                matrix[i][j] = in.nextInt();
//            }
//        }
//        int target = 10;
//        System.out.println(Arrays.toString(Search(matrix, target)));
//    }
//
//    //Linaer Search
//    private static int[] linearSearch(int[][] matrix, int target) {
//        for (int row = 0; row < matrix.length; row++) {
//            for (int col = 0; col < matrix[row].length; col++) {
//                if(matrix[row][col] == target){
//                    return new int[]{row,col};
//                }
//            }
//        }return new int[]{-1,-1};
//    }
//
//    //Binary Search
//    private static int[] binarySearch(int[][] matrix, int target){
//        int row = 0;
//        int col = matrix[row].length - 1;
//        while(row < matrix.length && col >=0){
//            if(target == matrix[row][col]){
//                return new int[] {row,col};
//            }
//            if(target < matrix[row][col]){
//                col --;
//            } else if (target > matrix[row][col]) {
//                row ++;
//            }
//        }
//        return new int[] {-1,-1};
//    }
//
//    //Binary Search
//    private static int[] binarySearch2(int[][] matrix, int target){
//        for (int i = 0; i < matrix.length; i++) {
//            int col = matrix.length -1;
//            if(target >= matrix[i][0] && target <= matrix[i][col]){
//                int result = bsearch(matrix[i], target);
//                if(result != -1){
//                    return new int[] {i,result};
//                }
//            }
//        }
//        return new int[]{-1,-1};
//    }
//
//    private static int bsearch(int[] matrix, int target) {
//        int start = 0;
//        int end = matrix.length - 1;
//        while(start <= end){
//            int mid = (start + end) / 2;
//            if(target == matrix[mid]){
//                return mid;
//            }
//            if(matrix[mid] < target){
//                start = mid + 1;
//            }if (matrix[mid] > target) {
//                end = mid - 1;
//            }
//        }
//        return -1;
//    }
//
//    //Optimal Approach
//    private static int[] Search(int[][] matrix, int target){
//        int start = 0;
//        int end = matrix.length - 1;
//        while(start <= end){
//            int mid = (start + end) / 2;
//            int row = mid /m;
//            int col = mid % m;
//            if(matrix[row][col] == target)
//                return new int[]{row,col};
//            else if(matrix[row][col] < target){
//                end = mid - 1;
//            }else{
//                start = mid + 1;
//            }
//        }
//        return new int[]{-1,-1};
//    }
//}
//
