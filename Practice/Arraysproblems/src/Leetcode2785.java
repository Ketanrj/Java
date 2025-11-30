import java.util.PriorityQueue;

public class Leetcode2785 {
    public static void main(String[] args) {
        String s = "lEetcOde";
        System.out.println(sortVowels(s));
    }

    private static String sortVowels(String s) {
        StringBuilder result = new StringBuilder(s);
        PriorityQueue<Character> pq = new PriorityQueue<>();
        for (int i = 0; i < s.length(); i++) {
            if("aeiouAEIOU".indexOf(s.charAt(i)) != -1){
                pq.add(s.charAt(i));
            }
        }
        for (int i = 0; i < result.length(); i++) {
            if ("aeiouAEIOU".indexOf(result.charAt(i)) != -1){
                char ch = pq.poll();
                result.setCharAt(i,ch);
            }
        }
        return result.toString();
    }
}
