import java.util.ArrayList;

public class Stringsubsequence {
    public static void main(String[] args) {
        String str = "ABCDEFGHI";
        System.out.println(subSet1(str, " "));
    }

    private static void skipA(String str, String ans) {
       if(str.isEmpty()){
           System.out.println(ans);
           return;
       }
       char ch = str.charAt(0);

       if(ch == 'a'){
           skipA(str.substring(1), ans);
       }else{
           skipA(str.substring(1), ans + ch);
       }
    }

    private static void rev(String str, String ans) {
        if(str.isEmpty()){
            System.out.println(ans);
            return;
        }
        char ch = str.charAt(0);
        rev(str.substring(1), ch + ans);
    }

    private static String skipApple(String str) {
        if(str.isEmpty()){
            return "";
        }
        char ch = str.charAt(0);

        if(str.startsWith("apple")){
            return skipApple(str.substring(5));
        }else{
           return ch +  skipApple(str.substring(1));
        }
    }

    public static String subSet(String str, String Add){
        if(str.isEmpty()){
            return Add;
        }
        char ch = str.charAt(0);
        String left = subSet(str.substring(1), Add + ch);
        String right = subSet(str.substring(1), Add );

        Add = left + right;
        return Add;
    }

    public static ArrayList<String> subSet1(String str, String Add){
        ArrayList<String> list = new ArrayList<>();
        return helper(str, Add, list);
    }

    private static ArrayList<String> helper(String str, String add, ArrayList<String> list) {
        if(str.isEmpty()){
            list.add(add);
            return list;
        }
        char ch = str.charAt(0);
        helper(str.substring(1), add + ch, list);
        helper(str.substring(1), add, list);

        return list;
    }

    public static ArrayList<String> subSec(String str, String ans){
        ArrayList<String> list = new ArrayList<>();
        if(str.isEmpty()){
            list.add(ans);
            return list;
        }
        char ch = str.charAt(0);
        ArrayList<String> left = subSec(str.substring(1), ans + ch);
        ArrayList<String>  right = subSec(str.substring(1), ans);

        left.addAll(right);

        return left;
    }
}
