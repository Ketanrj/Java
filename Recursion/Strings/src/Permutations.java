import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class Permutations {
    public static void main(String[] args) {
        String str = "abc";
        int[] arr ={1,2,3,4,5,6,7};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
//        System.out.println(permutList("", str));

    }

    public static void permut(String ans, String str){
        if(str.isEmpty()){
            System.out.print(ans+" ");
            return;
        }
        char ch = str.charAt(0);
        for (int i = 0; i < ans.length() + 1; i++) {
            String f = ans.substring(0,i);
            String s = ans.substring(i ,ans.length());

            permut(f+ch+s, str.substring(1));
        }
    }

    public static int countPermut(String ans, String str){
        if(str.isEmpty()){
            return 1;
        }
        int totalcount = 0;
        char ch = str.charAt(0);
        for (int i = 0; i < ans.length() + 1; i++) {
            String f = ans.substring(0,i);
            String s = ans.substring(i ,ans.length());
            totalcount += countPermut(f+ch+s, str.substring(1));
        }
        return totalcount;
    }

    public static ArrayList<String> permutList(String ans, String str){
        if(str.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(ans);
            return list;
        }
        ArrayList<String> newList = new ArrayList<>();
        char ch = str.charAt(0);
        for (int i = 0; i < ans.length() + 1; i++) {
            String f = ans.substring(0,i);
            String s = ans.substring(i ,ans.length());

            newList.addAll(permutList(f+ch+s, str.substring(1)));
        }
        Collections.sort(newList);
        return newList;
    }

    public static void reverse(int[] arr){
        int start = 0;
        int end = arr.length - 1;
        while(start <= end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}







//String p1 = str.substring(0,0) + ch + str.substring(0);
//String p2 = str.substring(0,1) + ch + str.substring(1);
//String p3 = str.substring(0,2) + ch + str.substring(2);