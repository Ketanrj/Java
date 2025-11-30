import java.util.Stack;

public class QueueusingStack{
    private Stack<Integer> First;
    private Stack<Integer> Second;

    public QueueusingStack(){
        First = new Stack<>();
        Second = new Stack<>();
    }

    public void push(int value){
        First.push(value);
    }

    public int pop(){
        while(!First.isEmpty()){
            int item = First.pop();
            Second.push(item);
        }
        int removed = Second.pop();
        while(!Second.isEmpty()){
            First.push(Second.pop());
        }

        return removed;
    }

    public int peek(){
        while(!First.isEmpty()){
            int item = First.pop();
            Second.push(item);
        }
        int item = Second.peek();
        while(!Second.isEmpty()){
            First.push(Second.pop());
        }

        return item;
    }

    public boolean empty() {
        return First.isEmpty();
    }
}
