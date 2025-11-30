import java.util.Arrays;

// BINARY SEARCH Integer
public class Main {
    public static void main(String[] args) {
//        Linear Search Algorithm
//        starts from the 0index to n and searches for the element and return the index
        int[] ar = {1,8,2,3,5,9,7};
        int target = 8;
        int ans = linearsrh(ar,target);
        System.out.println(ans);
    }
    static int linearsrh(int[] ar, int target){
        for (int index = 0; index < ar.length; index++) {
            if(ar[index] == target)
                return index;
        }
        return -1;
    }
}

// BINARY SEARCH STRING

class Lrstrsrh{
    public static void main(String[] args) {
        String str = "Hello";
        char t = 'a';
        int ans = lrstrsrh(str, t);
        System.out.println(ans);
        System.out.println(Arrays.toString(str.toCharArray()));

        char ch1 = search(str, 'l');
        System.out.println(ch1);
    }

    private static int lrstrsrh(String str, char t) {
        for (int index = 0; index < str.length(); index++) {
            if(t == str.charAt(index))
                return index;
        }
        return -1;
    }

    private static char search(String str, char t){
        for (int index = 0; index < str.length(); index++) {
            if(t == str.charAt(index))
                return t;
        }
        return 'n';
    }

}
