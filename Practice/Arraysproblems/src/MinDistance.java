import java.util.Arrays;

public class MinDistance {
    public static void main(String[] args) {
        int[] stations = {3, 6, 12, 19, 33};
        int k = 2;
        int[] arr = {0, 0};
        arr = FindMaxDistance(stations, stations.length - 1);
        int max = arr[0];
        int secondMax = arr[1];

    }

        public static double minMaxDist(int[] stations, int K) {
            // code here
            return 0.0;
        }

        public static int[] FindMaxDistance(int[] arr, int n){
        int max = arr[n] - arr[n-1];
        int secondMax = arr[n-1] - arr[n-2];

        return new int[]{max, secondMax};
        }


}
