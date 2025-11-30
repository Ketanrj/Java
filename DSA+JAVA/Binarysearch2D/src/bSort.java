import java.util.Arrays;

public class bSort {
    public static void main(String[] args) {
        int[] ar = {8,6,4,2,0};
        bubbleSort(ar);
        System.out.println(Arrays.toString(ar));
    }
    static void bubbleSort(int[] ar) {
        boolean notSwap = false;
        for (int i = 0; i < ar.length; i++) {
            for (int j = 1; j < ar.length - i; j++) {
                if(ar[j] < ar[j-1]){
                    int temp = ar[j-1];
                    ar[j-1] = ar[j];
                    ar[j] = temp;
                    notSwap = true;
                }
            }
            if(!notSwap){
                break;
            }
        }
    }
}
