import java.util.Arrays;

public class Leet_canBeTypedWords {
    public static void main(String[] args) {
        String text = "hello world";
        String brokenLetters = "ad";

        String[] str = text.split("\\s+");
//        System.out.println(Arrays.toString(str));

        int ans = canBeTypedWords(text, brokenLetters);
        System.out.println(ans);
    }

    public static int canBeTypedWords(String text, String brokenLetters) {
        String[] str = text.split("\\s+");
        int count = 0;
        for (String word : str){
            boolean canBetTyped = true;
            for (char ch : brokenLetters.toCharArray()){
                if(word.indexOf(ch) != -1){
                    canBetTyped = false;
                    break;
                }
            }
            if(canBetTyped){
                count++;
            }
        }
        return count;
    }
}
