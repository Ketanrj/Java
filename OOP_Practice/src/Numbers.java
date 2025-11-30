
public class Numbers {
    //Instance Variable
    public int a;
    public int b;
    public static int d;

    static {
        System.out.println("We are inside static block !");
        System.out.println("FCUCKK");
    }

    //methods
    public void sum(int num, int num1){
        this.a = num;
        this.b = num1;
        System.out.println(a+b);
    }

    public void sub(){
        if(a>b){
            System.out.println(a-b);
        }
        System.out.println(b-a);
    }

    @Override
    public String toString() {
        return "a:"+this.a + " b:"+this.b;
    }
}
