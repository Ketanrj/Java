public class Patterns {
    public static void main(String[] args) {
        pattern20(5);
//        int a = 5;
//        char ch = (char) ('A' + a-1);
//
//        System.out.println(ch);
//        String str = new String("Java");
//        String str1 = "Java";
//        String str2 = "Java";
//        System.out.println(str2 == str1);
//        
//        int x =5;
//        int y = 2;
//        System.out.println(x/y);
//
//        int num = 10;
//        System.out.println(num++);
//        System.out.println(++num);
    }

    static void pattern1(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern2(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <=row; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }

    static void pattern3(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(row+" ");
            }
            System.out.println();
        }
    }

    static void pattern4(int n){
        for (int row = 1; row <=n ; row++) {
            for (int col = 1; col <=n-row+1 ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern5(int n){
        for (int row = 1; row <=n ; row++) {
            for (int col = 1; col <=n-row+1 ; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }

    static void pattern6(int n){
        for (int row = 0; row < n; row++) {
            for (int space = 1; space < n-row; space++) {
                System.out.print(" ");
            }
            for (int col = 0; col < row*2+1 ; col++) {
                System.out.print("*");
            }
            for (int space = 1; space < n-row; space++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void pattern7(int n){
        for (int row = 0; row < n; row++) {
//            Space
            for (int space = 0; space < row; space++) {
                System.out.print(" ");
            }
//            Pattern
            int fr = (2*n)-(2*row+1);
            for (int star = 0; star <fr; star++) {
                System.out.print("*");
            }
//            space
            for (int space = 0; space < row; space++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void pattern8(int n){
        pattern6(n);
        pattern7(n);
    }
    
    static void pattern9(int n){
        for (int row = 1; row <= 2*n-1; row++) {
            int stars = row;
            if(row > n){
                stars = 2*n-row;
            }
            for (int col = 1; col <= stars; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern10(int n){
        int space = 2*(n-1);
        for (int row = 1; row <= n; row++) {
//            Number
            for (int col = 1; col <=row; col++) {
                System.out.print(col);
            }
//            space
            for (int i = 1; i <=space; i++) {
                System.out.print(" ");
            }
//            Number
            for (int col = row; col>=1; col--) {
                System.out.print(col);
            }
            System.out.println();
            space -=2;
        }
    }

    static void pattern11(int n){
        int num =1;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col <=row; col++) {
                System.out.print(num+" ");
                num = num+1;
            }
            System.out.println();
        }
    }
    
    static void pattern12(int n){
        for (int row = 0; row <n; row++) {
            for (char i = 'A'; i <= 'A'+row; i++) {
                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }
    
    static void pattern13(int n){
        for (int row = 0; row <= n; row++) {
            for (char ch = 'A'; ch <= 'A' +n-row; ch++) {
                System.out.print(ch+" ");
            }
            System.out.println();
        }
    }

    static void pattern14(int n){
        char ch = 'A';
        for (int i = 1; i <=n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(ch+" ");
            }
            ch ++;
            System.out.println();
        }
    }

    static void pattern15(int n){
        for (int i = 0; i <n; i++) {
            //Space
            for (int j = 0; j < n-i+1; j++) {
                System.out.print(" ");
            }
            //ABC
            char ch = 'A';
            int breakpoint = (2*i+1) /2;
            for (int j = 1; j <= 2*i+1; j++) {
                System.out.print(ch);
                if(j<=breakpoint) ch++;
                else ch--;
            }
            //Space
            for (int j = 0; j <n-i+1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void pattern16(int n) {
        for (int i = 0; i < n; i++) {
            char ch = (char)('A' + n - 1 - i); // Start from 'E', 'D', 'C', etc.
            for (int j = 0; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }

    static void pattern17(int n){
        for (int i = 0; i < n; i++) {
            //star
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }
            //space
            for (int j = 1; j<=i*2; j++) {
                System.out.print(" ");
            }
            //star
            for (int j = 0; j <n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

   static void pattern18(int n){
        int space = 2*n-1-1;
       for (int i = 1; i <= 2*n-1; i++) {
           //star
           int star = i;
           if(i>n) star = 2*n-i;
           for (int j = 1; j <= star; j++) {
               System.out.print("*");
           }
           //space
           for (int j = 1; j <= space; j++) {
               System.out.print(" ");
           }
           //star
           for (int j = 1; j <= star; j++) {
               System.out.print("*");
           }
           System.out.println();
           if(i<n){ space = space-2;}
           else space +=2;
       }
   }

   static void pattern19(int n){
       for (int i = 0; i < n; i++) {
           for (int j = 0; j < n; j++) {
               if(j==0 || i==0 || j == n-1 || i==n-1){
                   System.out.print("⭐");
               }else{
                   System.out.print("   ");
               }
           }
           System.out.println();
       }

   }

   static void pattern20(int n){

   }



}
//    static void patterntriangle(int n){
//        for (int row = 0; row < n; row++) {
//            for (int space = 0; space < n-row-1 ; space++) {
//                System.out.print(" ");
//            }
//            for (int col = 0; col <2*row+1; col++) {
//                System.out.print("*");
//            }
//            for (int space = 0; space < n-row-1; space++) {
//                System.out.print(" ");
//            }
//            System.out.println();
//        }
//    }


