public class Main {
    public static void main(String[] args) {
        IntWrapper num1 = new IntWrapper(10);
        IntWrapper num2 = new IntWrapper(20);


        swap(num1, num2);
        System.out.println("num1:"+num1.num+ " num2:"+num2.num );
    }

    static void swap(IntWrapper a, IntWrapper b) {
        int temp = a.num;
        a.num = b.num;
        b.num = temp;
    }
}

    class IntWrapper {
        int num;

        IntWrapper(int value){
            this.num = value;
        }
    }