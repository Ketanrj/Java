public class CountChars {
    public static void main(String[] args) {
        String[] words = {"cat","bt","hat","tree"};
        String chars = "atach";
        System.out.println(countCharacters(words, chars));

    }
    public static int countCharacters(String[] words, String chars) {
        int sum = 0;
        for (String str : words) {
                if(str.indexOf(chars) != -1){
                    sum += str.length();
                }
        }
        return sum;
    }
}
