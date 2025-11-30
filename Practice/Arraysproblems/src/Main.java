import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,6,8};
        int[] arr = {2,0,3,1,4,3};
        int[] arr2 = {1,2,0,4,0,3};
        moveZerotoEndinPlace(arr2);
        System.out.println(Arrays.toString(arr2));
        String str = " ";
//        System.out.println(Arrays.toString(moveZerotoEnd(nums)));
//        System.out.println(Arrays.toString(product(nums)));
//        System.out.println(palindrome(str));
//        moveZeroestoEnd(nums);
//        rightRotateinPlace(nums, 1);
//        leftRotate(nums, 10);
//        System.out.println(Arrays.toString(nums));
    }




    // Return New Array with products of original array expect i;
    private static int[] product (int[] arr){
        int n = arr.length;
        int[] num = new int[n];
        for (int i = 0; i < n; i++) {
            int product = 1;
            for (int j = 0; j < n; j++) {
                if (i != j && arr[j] != 0){
                    product *= arr[j];
                }
            }
                if( arr[i] != 0) {
                    num[i] = product;
                }
        }
        return num;
    }


    //Check Whether the String is Palindrome or not
    public static boolean palindrome (String str){
        char[] arr = str.toCharArray();
        int s = 0;
        int e = str.length() - 1;
        while (s <= e) {
            char ch = arr[s];
            arr[s] = arr[e];
            arr[e] = ch;

            s++;
            e--;
        }
        String str2 = new String(arr);

        return str.equals(str2);
    }

    //Left Rotate an Array
    public static int[] leftRotate (int[] arr, int d){
        int n = arr.length;
        d = d % n;
        int[] temp = new int[d];
        //copy d.. elements
        for (int i = 0; i < d; i++) {
            temp[i] = arr[i];
        }
        // Shift org array
        for (int i = d; i < n; i++) {
            arr[i - d] = arr[i];
        }

        //copy from temp to arr
        for (int i = 0; i < d; i++) {
            //n - d + i : If d > n;
            arr[n - d+i] = temp[i];
        }

        return arr;
    }

    //Left Rotate in Place
    public static void leftRotateinPlace (int[] arr, int k){
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, n-k-1);
        reverse(arr, n-k , n-1);
    }

    //Left Rotate in Place
    public static void rightRotateinPlace (int[] arr, int k){
        int n = arr.length;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k-1);
        reverse(arr, k , n-1);
    }

    private static void reverse (int[] arr, int start, int end){
        while (start <= end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void moveZerotoEndinPlace(int[] arr){
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] == 0){
                    for (int j = i+1; j < arr.length; j++) {
                        if(arr[j] != 0){
                            int temp = arr[i];
                            arr[i] = arr[j];
                            arr[j] = temp;
                            break;
                        }
                    }
                }
                //increase i by 1
            }
    }

    public static int[] moveZerotoEnd(int[] arr){
        int[] nums = new int[arr.length];
        int j = 0;
            for (int i = 0; i < arr.length; i++) {
                    if(arr[i] != 0){
                        nums[j] = arr[i];
                        j++;
                }
            }
            return nums;
    }

    public static void moveZeroestoEnd(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == 0){
                for (int j = i+1; j < arr.length; j++) {
                    if(arr[j] != 0){
                        int temp = arr[j];
                        arr[j] = arr[i];
                        arr[i] = temp;
                        break;
                    }
                }
            }
        }
    }

    //
}