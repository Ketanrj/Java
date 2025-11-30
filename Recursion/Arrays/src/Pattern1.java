import java.lang.reflect.Array;
import java.util.Arrays;

public class Pattern1 {
    public static void main(String[] args) {
//        patternRec(4,0);
        int[] a = {3,8,9,1,2};
        selectionSortRec2(a,a.length-1, 0,0);
        System.out.println();
        System.out.println(Arrays.toString(a));

    }

    public static void pattern(int n){
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n-row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void patternRec(int r, int c){
        if(r == 0 ){
            return;
        }
        if(c < r){
            patternRec(r, c+1);
            System.out.print('*');
        }else{
            patternRec(r-1, c-r);
            System.out.println();
        }
    }

    public static void bubbleSort(int[] arr, int i, int j){
        if(j == 0){
            return;
        }
        if(i < j){
            if(arr[i] > arr[i+1]){
                //swap
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
            bubbleSort(arr,i+1,j);
        }else {
            bubbleSort(arr, 0, j-1);
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int lastIndex = arr.length - 1 - i;
            int maxIndex = findmaxIndex(arr, 0,lastIndex);
            swap(arr, maxIndex, lastIndex);
        }
    }

    public static void swap(int[] arr, int maxIndex, int lastIndex){
        int temp = arr[maxIndex];
        arr[maxIndex] = arr[lastIndex];
        arr[lastIndex] = temp;
    }

    private static int findmaxIndex(int[] arr, int start, int end) {
        int max = 0;
        int index = 0;
        for (int i = start; i < end; i++) {
            if(arr[i] > max){
                max = arr[i];
                index = i;
            }
        }
        return index;
    }

    public static void selectionSortRec(int[] arr, int lastIndex){
        if(lastIndex == 0){
            return;
        }
        if(lastIndex < arr.length){
            int maxIndex = findmaxIndex(arr, 0, lastIndex);
            swap(arr, maxIndex, lastIndex);
            selectionSortRec(arr, lastIndex-1);
        }
    }

    public static void selectionSortRec2(int[] arr, int n, int i, int max){
        if(n == 0){
            return;
        }
        if(i < n){
            if(arr[i] > arr[max]){
                selectionSortRec2(arr, n, i+1, i);
            }else{
                selectionSortRec2(arr, n, i+1, max);
            }
        }else{
            int temp = arr[max];
            arr[max] = arr[n];
            arr[n] = temp;
            selectionSortRec2(arr, n-1, 0, 0);
        }
    }
}


