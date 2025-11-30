// https://leetcode.com/problems/find-smallest-letter-greater-than-target/description/
public class _744 {
    public static void main(String[] args) {
        char[] letters = {'a', 'c', 'd', 'f', 'g'};
        char result = nextGreatestLetter(letters,'g');
        System.out.println(result);
    }

    private static char nextGreatestLetter(char[] letters, int target) {
        int start = 0;
        int N = letters.length;
        int end = N -1;
        while(start <= end){
            int mid = start + (end - start) /2;

            if(target >= mid){
                start = mid+1;
            }else{
                end = mid - 1;
            }
        }
        return letters[start % N];
    }
}
