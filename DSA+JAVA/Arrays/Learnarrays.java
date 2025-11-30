import javax.imageio.stream.ImageInputStream;
import java.util.Arrays;
import java.util.Scanner;

public class Learnarrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//
////        1. Method to print Arrays : Arrays.toString(array_name);
//        int[] arr = {1, 2, 4, 6, 5};
//
//        System.out.println(Arrays.toString(arr));
//
//        //2. Method to print Arrays : Simple For loop
//
//        int[] arr2 = new int[5];
//
//        for (int i = 0; i < arr2.length; i++) {
//            arr2[i] = input.nextInt();
//        }
//        for (int i = 0; i < arr2.length; i++) {
//            System.out.print(arr2[i]+ " ");
//        }

//        3. Using Enhanced For/Foreach loop

        int[] arr3 = new int[6];

        for (int i = 0; i < arr3.length; i++) {
            arr3[i] = input.nextInt();
        }

        for(int i : arr3){
            System.out.print(i+ " ");
        }
    }
}

class arrays2D{
    public static void main(String[] args) {
        int[][] arr = new int[3][3];
        Scanner in = new Scanner(System.in);
////        Get Array Elements
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                arr[i][j] = in.nextInt();
//            }
//            System.out.println();
//        }
//
//        //        Print Array Elements
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
        int[][] arr2d = {
                {1, 2, 7},
                {4, 6, 3},
                {1, 9, 9}
        };

        for(int[] i : arr2d){
            System.out.println(Arrays.toString(i));
        }


        int[][] arr3 = {
                {1, 2 ,4, 6},
                {6, 7, 9, 8},
                {1, 9, 4, 7},
                {0, 2, 9, 8}
        };

        for(int[] element1 : arr3){
            for(int element2 : element1){
                System.out.print(element2+" ");
            }
            System.out.println();
        }




    }
}

