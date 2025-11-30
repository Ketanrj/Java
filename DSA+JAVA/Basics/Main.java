import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2;
        System.out.println("Enter an 2 Integers:");
        num1 = input.nextInt();
        num2 = input.nextInt();
        int add = num1 + num2;
        System.out.println("Addition is :" +add);
    }
}

class primitives {
    public static void main(String[] args) {
        int a = 10;
        float b = 60.26f;
        char c = 'K';
        double d = 46544464L;
        short e = 625;
        boolean f = true;
    }
}

class Nonprimitive {
    public static void main(String[] args) {
        String ketan = "Ketan Ravindra Jadhav";
        String newV = ketan.toLowerCase();
        String new2 = ketan.concat(" BE IT");
        int new3 = ketan.length();
        System.out.println(newV);
        System.out.println(new2);
        System.out.println("Length of String is:"+new3);

        char a = 'a';
        int c = Character.getNumericValue(a);
        int m = 5000;
        int result = (m/a);
        System.out.println(result);

    }
}

class Loops {
    public static void main(String[] args) {
    int num = 2;
    for(int inc = 1; inc <=10; inc ++){
        int result = num*inc;
        System.out.println("2*"+inc +"=" +result);
    }
    }
}


