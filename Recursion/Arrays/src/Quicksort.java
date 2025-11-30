import java.util.Arrays;

public class Quicksort {
    public static void main(String[] args) {
        int[] arr = {9, 2, 4, 7, 3, 6, 8};
        quickSort1(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void quickSort(int[] arr, int low, int hi) {
        if(low >= hi){
            return;
        }
        int s = low;
        int e = hi;
        int mid = (s + e) /2;
        int pivot = arr[mid];

        while(s <= e){
            while(arr[s] < pivot){
                s++;
            }
            while (arr[e] > pivot){
                e--;
            }
            if(s <= e){
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }
        //pivot is at correct index
        quickSort(arr, low, e);
        quickSort(arr, s, hi);
    }

    private static void quickSort1(int[] arr){
        int low = 0;
        int hi = arr.length -1;

        while(low <= hi){
            int s = low;
            int e = hi;
            int mid = (s+e) /2;
            int pivot = arr[mid];

            while (s <= e){
                while (arr[s] < pivot){
                    s++;
                }
                while(arr[e] > pivot){
                    e--;
                }

                if(s <= e){
                    int temp = arr[s];
                    arr[s] = arr[e];
                    arr[e] = temp;
                    s++;
                    e--;
                }
            }
        }
    }
}
