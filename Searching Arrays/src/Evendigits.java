public class Evendigits {
    public static void main(String[] args) {
        int[] ar = {12, 345, 2, 6, 7896};
        int ans = findNumbers(ar);
        System.out.println(ans);
        System.out.println(countdigit(4000));
        System.out.println(even(40));
    }

    private static int findNumbers(int[] ar) {
        int count = 0;
        for(int n : ar){
            if(even(n))
                count ++;
        }
        return count;
    }

    private static boolean even(int num) {
        int number = countdigit(num);
        return number % 2 == 0;
    }

    private static int countdigit(int num) {
       return (int) (Math.log10(num) +1);
    }
}


//    private static int countdigit(int num) {
//        int count = 0;
//        if(num == 0){
//            return 1;
//        }
//        while(num >0){
//            num = num/10;
//            count++;
//        }
//        return count;
//    }