package statics;

public class Staticdemo {
    //Staic variable
    static int count = 0;

    //instance vairable
    String string;

    public Staticdemo(String name){
        count++;
        this.string = name;
    }

    //static method
    static void counter(){
        System.out.println("No of object are:" +count);
    }

    //instance method
    void display(){
        System.out.println("Name:" +string);
    }

    public static void main(String[] args) {
        Staticdemo obj = new Staticdemo("Object1");
        Staticdemo obj1 = new Staticdemo("Object2");
        Staticdemo obj2 = new Staticdemo("Object3");
        Staticdemo obj3 = new Staticdemo("Object4");
        Staticdemo.counter();
    }
}


