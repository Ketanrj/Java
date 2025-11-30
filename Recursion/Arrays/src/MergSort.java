import java.util.Arrays;

public class MergSort {
    public static void main(String[] args) {
        int[] arr = {3,8,9,4,2,1};
        mergeSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static int[] mergeSort(int[] arr){
        if(arr.length <= 1){
            return arr;
        }
        int mid = arr.length / 2;

        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(left, right);

    }

    private static int[] merge(int[] left, int[] right) {
        int[] main = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;
        while(i < left.length && j < right.length){
            if(left[i] < right[j]){
                main[k] = left[i];
                i++;
            }else{
                main[k] = right[j];
                j++;
            }
            k++;
        }
        while(i < left.length){
            main[k] = left[i];
            i++;
            k++;
        }

        while(j < right.length){
            main[k] = right[j];
            j++;
            k++;
        }

        return main;
    }


    public static void MergeSortInPlace(int[] arr, int s, int e){
        if(e - s == 1){
            return;
        }
        int m = (s+e) /2;

        MergeSortInPlace(arr, s, m);
        MergeSortInPlace(arr, m, e);

        MergeInPlace(arr, s, m, e);
    }

    private static void MergeInPlace(int[] arr, int s, int m, int e) {
        int[] mix = new int[e-s];

        int i = s;
        int j = m;
        int k = 0;

        while (i < m && j < e){
            if(arr[i] < arr[j]){
                mix[k] = arr[i];
                i++;
            }else{
                mix[k] = arr[j];
                j++;
            }
            k++;
        }
        while (i < m){
            mix[k] = arr[i];
            i++;
            k++;
        }
        while (j < e){
            mix[k] = arr[j];
            j++;
            k++;
        }

        for (int l = 0; l < mix.length; l++) {
            arr[s+l] = mix[l];
        }
    }
}
