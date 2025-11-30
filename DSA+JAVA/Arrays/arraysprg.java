import java.util.Arrays;

public class arraysprg {
    public static void main(String[] args) {
        int[] ar = {6, 7, 8, 9, 10, 2};
        swap(ar);
    }
    static void swap(int[] arr){
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;

        System.out.println(Arrays.toString(arr));
    }
}


class maxarray{
    public static void main(String[] args) {
        int[] arr = {9,1,1,81,1,0};
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}


//Bubble sort
class Bubblesort {
    public static void main(String[] args) {
        int[] arr = {20,19,17,16,14,15};
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length -1 - i; j++) {
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int ar : arr){
            System.out.print(ar+ " ");
        }
    }
}

class reverse {
    public static void main(String[] args) {
        int[] arr = {1, 7, 8, 6, 4, 83};
        rev(arr);
    }
    private static void rev(int[] ar){
            int n = ar.length;
            for (int i = 0; i < n / 2; i++) {
                int j = n - 1 - i;  // Correctly calculate the index to swap with
                int temp = ar[i];
                ar[i] = ar[j];
                ar[j] = temp;
            }
            System.out.println(Arrays.toString(ar));
        }
}
