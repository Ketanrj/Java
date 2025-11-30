    import java.util.ArrayList;
    import java.util.HashSet;

public class Median {
    public static void main(String[] args) {
        int[] arr = {1,2};
        int[] arr2 = {3,4};
        double ans = findMedianSortedArrays(arr,arr2);
        System.out.println(ans);
    }
        public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
            ArrayList<Integer> list = UnionofArrayHashSet(nums1, nums2);
            int start = 0;
            int end = list.size()-1 ;
            while(start <= end){
                double mid = (double) (start + end) /2;
                if((mid % 2) != 0){
                    double left = mid - start;
                    double right = end - mid;
                    if(left > right){
                        int ans = list.get((int)mid-1);
                        return list.get(ans) + list.get((int)mid);
                    }else{
                        int ans2 = list.get((int)mid+1);
                        return list.get(ans2) + list.get((int)mid);
                    }
                }
            }
            return -1;

        }

        public static ArrayList<Integer> UnionofArrayHashSet(int[] arr1, int[] arr2){
            HashSet<Integer> hashSet = new HashSet<>();
            //arr1
            for (int i = 0; i < arr1.length; i++) {
                hashSet.add(arr1[i]);
            }//arr2
            for (int i = 0; i < arr2.length; i++) {
                hashSet.add(arr2[i]);
            }
            return new ArrayList<>(hashSet);
        }
}
