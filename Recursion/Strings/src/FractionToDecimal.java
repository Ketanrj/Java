import com.sun.tools.javac.Main;

import java.util.*;

public class FractionToDecimal {
    public static void main(String[] args) {
        int numerator = 2;
        int denominator = 3;
        System.out.println(fractionToDecimal(2,2));

    }

    public static String fractionToDecimal(int numerator, int denominator) {
       StringBuilder str = new StringBuilder();
       HashMap<Integer, Integer> map = new HashMap<>();
       double rem = (double) numerator % denominator;

       str = new StringBuilder("Hello");

       return str.toString();
    }
}
