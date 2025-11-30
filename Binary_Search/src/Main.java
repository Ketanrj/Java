//Binary Search
public class Main {
    public static void main(String[] args) {
        int n = 165978661;
        int f = 6;
        int count = 0;
        while(n>0){
             int temp = n % 10;
             if(temp == f){
                 count = count +1;
             }
             n=n/10;
        }
        System.out.println(count);

        int num = 1234;
        int num2 = 0;
        while(num >0){
            int temp = num % 10;
            num2 = num2*10 + temp;
            num = num / 10;
        }
        System.out.println(num2);
    }

//    private static int bSearch(int[] ar, int target) {
//        int start = 0;
//        int end = ar.length-1;
//        while(start <= end) {
//        int mid = (start + end) /2;
//            if(target < ar[mid]){
//                end = mid -1;
//
//            }else if(target > ar[mid]){
//                start = mid+1;
//            }else
//                return mid;
//        }
//        return -1;
//        }

    }