import java.util.ArrayList;
import java.util.Arrays;

public class DivideString {
    public static void main(String[] args) {
        String s = "abcdefghij";
        System.out.println(Arrays.toString(divideString(s, 4, 'x')));
    }

    public static String[] divideString(String s, int k, char fill){
        ArrayList<String> list = new ArrayList<>();
        StringBuilder str = new StringBuilder(s);

        while (str.length() % k != 0){
            str.append(fill);
        }
        System.out.println(str);
            for (int i=k; i<= str.length(); i+=k){
                list.add(str.substring(i - k, i));
            }
        return list.toArray(new String[0]);
    }
}
