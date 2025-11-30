public class Main {
    public static void main(String[] args) {
       String str = "KETAN";
        System.out.println(rev2(str));

        System.out.println(removeDigits("123HELLO23"));

        for (int i = 0; i < 10; i++) {
            System.out.print(fibo(i)+ " ");
        }
        System.out.println();
        System.out.println(fact(4));
    }

    static String reverse(String str) {
        char[] arr = str.toCharArray();
        int l = arr.length;
        int start = 0;
        int end = l-1;
        while(start < end){
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return new String(arr);
    }

    static String rev2(String str){
        char[] arr = str.toCharArray();
        int n = arr.length;
        for(int i=0; i<n;i++){
            arr[i] = str.charAt(n-1-i);
        }
        return new String(arr);
    }

    static String removeDigits(String Str){
        int l = Str.length();
        String result = "";
        for (int i = 0; i < l; i++) {
            if(!Character.isDigit(Str.charAt(i))){
                result += Str.charAt(i);
            }
        }
        return result;
    }


    static int fibo(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        int first = 0;
        int second = 1;
        int num = 0;

        for (int i = 2; i <= n; i++) {
            num = first + second;
            first = second;
            second = num;
        }

        return num;
    }

    static int fact(int n){
        if( n == 0 || n == 1){
            return 1;
        }else{

            for (int i = 0; i < n; i++) {
                num = num*n;
                n--;
            }
        }
        return num;
    }

}