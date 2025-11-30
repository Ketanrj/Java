import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Union_Intersection {
    public static void main(String[] args) {
        int[] arr = {1,2,};
        int[] nums = {3,4};
        ArrayList<Integer> list = UnionofArrayHashSet(arr, nums);
        for( int a : list){
            System.out.print(a+" ");
        }
        list.size();
        System.out.println(list.get(3));
    }

    public static ArrayList<Integer> UnionofArray(int[] arr1, int[] arr2){
        ArrayList<Integer> list = new ArrayList<>();
        //arr1
        for (int i = 0; i < arr1.length; i++) {
            if(!list.contains(arr1[i])){
                list.add(arr1[i]);
            }
        }//arr2
        for (int i = 0; i < arr2.length; i++) {
            if(!list.contains(arr2[i])){
                list.add(arr2[i]);
            }
        }
        return list;
    }

    public static ArrayList<Integer> UnionofArrayHashSet(int[] arr1, int[] arr2){
        HashSet<Integer> hashSet = new HashSet<>();
        //arr1
        for (int i = 0; i < arr1.length; i++) {
            hashSet.add(arr1[i]);
        }//arr2
        for (int i = 0; i < arr2.length; i++) {
                hashSet.add(arr2[i]);
        }
        return new ArrayList<>(hashSet);
    }
}
