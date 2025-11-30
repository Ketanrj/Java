import java.util.Scanner;

public class functions {
    public static void main(String[] args) {
        String grt = greeting();
        System.out.println(grt);
        int sum = Add(5,8);
        System.out.println("Addition is :"+sum);
    }
    static String greeting(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your Name:");
        String str = in.nextLine();
        return "Welcome " + str;
    }
    static int Add(int num1, int num2){
        return num1 + num2;
    }
}
