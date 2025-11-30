package Singleton;

/*
Singleton is a class which has only one object. We can create it by declaring the constructor as private.
And creating an instance within the class itself
 */
public class Singleton {
    private int count = 0;
    private static Singleton instance;

    private Singleton(){
        count++;
        System.out.println("I am the instance no:"+count);
    }

    @Override
    public String toString() {
        return "I am the same object";
    }

    public static Singleton getInstance(){
       if(instance == null){
           instance = new Singleton();
       }
       return instance;
   }
}
