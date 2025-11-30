import java.util.Stack;

public class Main {

    public static void main(String[] args) throws Exception {
        QueueusingStack queue = new QueueusingStack();
        queue.push(2);
        queue.push(4);
        queue.push(8);
        queue.push(9);
        queue.push(3);
        System.out.println(queue.pop());
        System.out.println(queue.pop());
        System.out.println(queue.pop());
        queue.push(8);
        System.out.println(queue.pop());
        System.out.println(queue.pop());
        System.out.println(queue.pop());
    }
}