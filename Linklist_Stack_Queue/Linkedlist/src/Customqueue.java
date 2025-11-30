public class Customqueue {
    protected int end = -1;
    private int[] arr;
    private int DEFAULT_SIZE = 10;


    Customqueue(int size){
        this.arr = new int[size];
    }

    Customqueue(){
        this.arr = new int[DEFAULT_SIZE];
    }

    public void add(int value){
        end++;
        if(end == arr.length){
            System.out.println("Queue is full cannot insert elements");
        }else{
            arr[end] = value;
        }
    }

    public void get(){
        System.out.println(arr[0]);
    }

    public void remove(){
        int removed = arr[0];
        for (int i = 0; i < end; i++) {
            arr[i] = arr[i+1];
        }
        end--;
        System.out.println("Removed->"+ removed);
    }

    public void display(){
        for (int i = 0; i <= end ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public void delete(int item){
        for (int i = 0; i < end; i++) {
            if(arr[i] == item){
                for (int j = i; j < end; j++) {
                    arr[j] = arr[j+1];
                }
            }
        }
        end--;
        display();
    }

}
