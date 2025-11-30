package statics;

public class Child extends Parent{
    //instance variable
    String name;

    Child(String string){
        this.name = string;
    }

    public static void main(String[] args) {
        Child ch1 = new Child("Ketan");
        Child ch2 = new Child("Ram");
        Child ch3 = new Child("Jack");

        System.out.println(Parent.example);

    }
}
