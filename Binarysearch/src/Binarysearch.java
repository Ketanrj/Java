public class Binarysearch {
    public static void main(String[] args) {
        int[] ar ={10,20,30,40,50,60,70,80,90};
        int target = 60;
        int result = Binary_search(ar,target);
        System.out.println(result);
    }

    private static int Binary_search(int[] ar, int target) {
    int start = 0;
    int end = ar.length - 1;

    while(start <= end){
        int mid = (start + end) /2;
        if(target > ar[mid]){
            start = mid +1;
        }else if( target < ar[mid]){
            end = mid -1;
        }else{
            return mid;
        }
    }
    return -1;
    }
}

