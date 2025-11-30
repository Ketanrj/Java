import java.rmi.UnknownHostException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,5,4,6,8,4,3,9};
        System.out.println(isSorted(arr, 0));
        System.out.println(Search(arr,4));
    }


    private static boolean isSorted(int[] arr, int index) {
        if(index == arr.length - 1){
            return true;
        }
        return arr[index] < arr[index+1] && isSorted(arr, index+1);
    }

    public static int Search1(int[] arr, int target){
        return helperSearch1(arr, target, 0);
    }

    public static int helperSearch1(int[] arr, int target, int index){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }else{
            return helperSearch1(arr, target, index+1);
        }
    }

    private static ArrayList<Integer> Search(int[] arr, int target) {
        ArrayList<Integer> list = new ArrayList<>();
        return helperSearch(arr, target, 0, list);
    }

    private static ArrayList<Integer> helperSearch(int[] arr, int target, int index, ArrayList<Integer> list) {
        if(index == arr.length){
            return list;
        }
        if(arr[index] == target ){
            list.add(index);
        }
        return helperSearch(arr, target, index+1, list);
    }
}
