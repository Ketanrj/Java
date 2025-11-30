package statics;

public class Parent {
    static int example;

    static {
        System.out.println("We are inside parents static block");
    }

//    String name;

    public Parent(){
        example++;
        System.out.println("Parent constructor");
    }
}
