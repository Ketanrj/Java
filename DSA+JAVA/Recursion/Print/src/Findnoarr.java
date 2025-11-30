import java.util.Arrays;

public class Findnoarr {
    public static void main(String[] args) {
        int[] arr = {2,1,1,4,2,4,6,2,1,4};
        int num = findNum4(arr);
        System.out.println(num);
    }

//    private static int findNum(int[] arr) {
//        int[] ar = bubblesort(arr);
//        for (int i = 0; i < ar.length; i+=2) {
//            if(i == ar.length - 1 || ar[i] != ar[i+1]){
//                return ar[i];
//            }
//        }
//        return -1;
//    }
//
//    private static int[] bubblesort(int[] arr) {
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i+1; j < arr.length; j++) {
//                if(arr[i] > arr[j]){
//                    int temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
//        return arr;
//    }

    private static int findNum2(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int count = 0;
            int num = arr[i];
            for (int j = 0; j < n; j++) {
                if(num == arr[j]){
                    count++;
                }
            }
            if(count == 1){
               return num;
            }
        }
        return -1;
    }

    private static int findNum3(int[] arr){
        int xor = 0;
        for (int i = 0; i < arr.length; i++) {
            xor = arr[i] ^ xor;
        }
        return xor;
    }

    private static int findNum4(int[] arr){
        int num = 0;
        for (int i = 0; i < arr.length; i++) {
            num += arr[i] % 3;
        }
        return num;
    }
}
