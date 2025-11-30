import java.util.Arrays;
import java.util.Scanner;

public class ShuffleArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of Array (should be even):");
        int n = in.nextInt(); // n is the size of the array (should be even)
        int[] result = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < result.length; i++) {
            result[i] = in.nextInt();
        }
        System.out.println("Shuffled Array: " + Arrays.toString(shuffle(result, n / 2)));
    }

    static int[] shuffle(int[] nums, int n) {
        int size = nums.length;
        int[] result = new int[size];
        int i = 0, j = n; // `i` starts at the beginning of the array, `j` at the middle
        int counter = 0;
        while(counter < size) {
            if(counter % 2 == 0) {
                result[counter] = nums[i++];
            } else {
                result[counter] = nums[j++];
            }
            counter++;
        }
        return result;
    }
}
