public class DynamicStack extends CustomStack {

    DynamicStack(){
        super();
    }

    @Override
    public void push(int value) {
        pointer++;
        if(pointer == this.arr.length){
            int[] temp = new int[DEFAULT_SIZE * 2];
            for (int i = 0; i < this.arr.length; i++) {
                temp[i] = this.arr[i];
            }
            this.arr = temp;
            this.arr[pointer] = value;
        }else{
            this.arr[pointer] = value;
        }
    }

    @Override
    public void print() {
        super.print();
    }
}
