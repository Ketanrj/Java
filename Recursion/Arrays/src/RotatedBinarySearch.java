public class RotatedBinarySearch {
    public static void main(String[] args) {
        int[] arr ={7,8,9,1,2,3,4,5};
        int[] nums = {4,5,6,6,7,0,1,2,4,4};
        int target = 4;
    }

    public static int rotatedBinSearch(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] == target){
                return mid;
            }
            if(arr[start] <= arr[mid]){
                if(target >= arr[start] && target <= arr[mid]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
            if(arr[mid] <= arr[end]){
                if(target >= arr[mid] && target <= arr[end]){
                    start = mid +1;
                }else{
                    end = mid -1;
                }
            }
        }
        return -1;
    }

    public static int recRotatedBinearch(int[] arr, int target, int start, int end) {
        int mid = (start + end) / 2;
        if(arr[mid] == target){
            return mid;
        }
        if (arr[start] <= arr[mid]) {
            if (target >= arr[start] && target <= arr[mid]) {
                return recRotatedBinearch(arr, target, start, mid-1);
            } else {
                return recRotatedBinearch(arr, target, mid+1, end);
            }
        }
        if (arr[mid] <= arr[end]) {
            if (target >= arr[mid] && target <= arr[end]) {
                return recRotatedBinearch(arr, target, mid + 1, end);
            } else {
                return recRotatedBinearch(arr, target, start, end - 1);
            }
        }
        return -1;
    }

    public static int SearchInRotatedSortedArray(int[] arr, int target){
        int start = 0;
        int end = arr.length -1;
        while (start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] == target){
                return mid;
            }
            //left half is sorted
            if(arr[mid] >= arr[start]){
                if(target >= start && target <= arr[mid]){
                    end = mid -1;
                }else{
                    start = mid + 1;
                }
            }
            //right half is sorted
            if(arr[mid] <= arr[end]){
                if(target >= arr[mid] && target <= arr[end]){
                    start = mid + 1;
                }else {
                    end = mid -1;
                }
            }
        }
        return -1;
    }

    public static int SearchInRotatedSortedArrayRecursive(int[] arr, int target, int start, int end){
            int mid = (start + end) / 2;
            if(target == arr[mid]){
                return mid;
            }
            //left half is sorted
            if(arr[mid] >= arr[start]){
                if(target >= start && target <= arr[mid]){
                    return SearchInRotatedSortedArrayRecursive(arr, target, start, mid -1);
                }else{
                    return SearchInRotatedSortedArrayRecursive(arr, target, mid + 1, end);
                }
            }
            //right half is sorted
            if(arr[mid] <= arr[end]){
                if(target >= arr[mid] && target <= arr[end]){
                    return SearchInRotatedSortedArrayRecursive(arr, target, mid + 1, end);
                }else {
                    return SearchInRotatedSortedArrayRecursive(arr, target, start, mid -1);
                }
            }
        return -1;
    }
}
