import java.util.Arrays;

public class Min {
    public static void main(String[] args) {
        int[] ar = {100,9,7,74,63,45,6};
//        Find MIN number;
        int ans = minnum(ar);
        System.out.println(ans);
    }

    private static int minnum(int[] ar) {
        int min = ar[0];
        for (int i = 1; i < ar.length; i++) {
            if(ar[i] < min)
                min = ar[i];
        }
        return min;
    }
}


class search2d{
    public static void main(String[] args) {
        int[][] ar = {
                {10,24,36,42},
                {23,42,63},
                {14,12,49}
        };
        int target  = 42;
        int[] result = srch(ar,target);    //start and end{row, col}
        System.out.println(Arrays.toString(result));

    }
    static int[] srch (int[][] arr, int target){
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if(arr[row][col] == target)
                    return new int[]{row, col};
            }
        }
        return new int[]{-1,-1};
    }
}
