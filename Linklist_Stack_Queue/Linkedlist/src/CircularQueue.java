public class CircularQueue {
    private int[] arr;
    private int DEFAULT_SIZE = 10;
    private int start = 0;
    private int end = 0;
    private int size = 0;


    CircularQueue(int size){
        this.arr = new int[size];
    }

    CircularQueue(){
        this.arr = new int[DEFAULT_SIZE];
    }

    public void add(int value) throws Exception{
       if(isFull()){
           throw new Exception("Cannot add Array is full");
       }else{
           arr[end++] = value;
           end = end % arr.length;
           size++;
       }
    }

    public void remove() throws Exception {
        if(isEmpty()){
            throw new Exception("Array is Empty");
        }else{
            start++;
            size--;
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == arr.length;
    }

    public void get(){
        System.out.println(arr[start]);
    }

    public void display(){
        int i = start;
        do {
            System.out.print(arr[i]+"->");
            i++;
            i = i % arr.length;
        }while(i != end);
    }


}
