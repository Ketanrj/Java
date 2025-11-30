import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr ={8,2,6,1,4,5,9,10,11};
        bubbleSortRec(arr, 0, 0, false);
        System.out.println(Arrays.toString(arr));
    }

    private static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if(arr[j] > arr[j+1]){
                    swap(arr, j, j+1);
                    swapped = true;
                }
                }
            //This means all the next elements are previously swapped
            if(!swapped){
                break;
            }
        }
    }

    public static void swap(int[] arr, int num1, int num2){
        int temp = arr[num2];
        arr[num2] = arr[num1];
        arr[num1] = temp;
    }

    public static void bubbleSortRec(int[] arr, int i, int j, boolean swapped){
        if (i == arr.length - 1) return;

        if (j < arr.length - 1 - i) {
            if (arr[j] > arr[j + 1]) {
                swap(arr, j, j + 1);
                swapped = true;
            }
            bubbleSortRec(arr, i, j + 1, swapped);
        } else {
            // One full pass done, go to next
            if (swapped) {
                bubbleSortRec(arr, i + 1, 0, false);
            } else {
                // No swaps means array is already sorted
                return;
            }
        }
    }

    public static void SelectionSort(int[] arr){
        int minIndex = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            minIndex = i;
            for (int j = i+1; j < n; j++) {
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            //Found Min element place it to correct index
            swap(arr, minIndex, i);
        }
    }
//
//    //Recursive Selection Sort
    public static void SelectionSortRecursive(int[] arr, int i, int j, int minIndex){
        if(i == arr.length){
            return;
        }
        if(j < arr.length){
            if(arr[j] < arr[minIndex]){
                minIndex = j;
            }
            SelectionSortRecursive(arr, i, j+1, minIndex);
        }else{
            swap(arr, minIndex, i);
            SelectionSortRecursive(arr, i+1, i+2, i+1);
        }
    }

}