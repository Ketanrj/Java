public class CustomStack {
    protected  int DEFAULT_SIZE = 10;
    protected int[] arr;
    static int pointer = -1;

    CustomStack(int size){
        this.arr = new int[size];
    }

    CustomStack(){
        this.arr = new int[DEFAULT_SIZE];
    }

    public void push(int value) throws Exception{
        pointer++;
        if(arr.length == pointer ){
            throw new Exception("Array is full");
        }
        this.arr[pointer] = value;
    }

    public void print(){
        for (int i = pointer; i >= 0 ; i--) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public void peek(){
        System.out.println("Peek:"+ arr[pointer] );
    }

    public void pop(){
        System.out.println("Pop:" +arr[pointer]);
        pointer--;
    }


}
