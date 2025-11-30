import java.util.Stack;

public class Linklist {

    public class Node{
        private int value;
        private Node next;

        public Node(int val){
            this.value = val;
            this.next = null;
        }
    }

    public Node head;
    public Node temp;

    public void getHead(){
        if(head == null) {
            System.out.println("Null");
        }else{
            System.out.println(head.value);
            
        }
    }

    public void insertFirst(int val){
       Node newNode = new Node(val);
       newNode.next = head;
       head = newNode;
    }

    public void insertLast(int val){
        Node newNode = new Node(val);
        if(head == null){
            insertFirst(val);
        }else {
            temp = head;
            while (temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void traverse(){
        if(head == null){
            System.out.print("Null");
        }
        else {
            temp = head;
            while (temp != null){
                System.out.print(temp.value+ " ");
                temp = temp.next;
            }
        }
    }

    public void insertAtPosition(int value, int position) {
        Node newNode = new Node(value);
        // If inserting at the start
        if (position == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }
        temp = head;
        // Traverse to the position before the desired one
        for (int i = 0; i < position - 1; i++) {
            if (temp == null) { // Position out of bounds
                throw new IndexOutOfBoundsException("Invalid position");
            }
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    //Find the length of the linkedlist
    public int length(){
            temp = head;
            int count = 0;
            while(temp != null){
                temp = temp.next;
                count++;
            }
            return count;
        }


    public int search(int num) {
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.value == num) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    public void deleteNode(int deleteVal){
        if(head.value == deleteVal){
            head = head.next;
            traverse();
        }else {
            Node del;
            temp = head;
            while (temp.value != deleteVal) {
                temp = temp.next;
            }
            del = head;
            while (del.next != temp) {
                del = del.next;
            }
            del.next = temp.next;
            System.out.println("Deleted Node is: " + temp.value);
            traverse();
        }
    }

    public void getMid(){
        int len = length()/2;
        temp = head;
        for (int i = 0; i < len; i++) {
            temp = temp.next;
        }
        while (temp != null){
            System.out.print(temp.value+" ");
            temp = temp.next;
        }
    }

    //Using Stack
    public void reverse(){
        temp = head;
        Stack<Integer> stack = new Stack<Integer>();
        while (temp != null){
            stack.push(temp.value);
            temp = temp.next;
        }
        temp = head;
        while (!stack.isEmpty()){
            temp.value = stack.pop();
            temp = temp.next;
        }
    }

    //In-place reverse
    public void reverse2(){
        Node prev = null;
        temp = head;
        while (temp != null){
            Node front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        head = prev;
        System.out.println();
        traverse();
    }


    public static void main(String[] args) {
        Linklist list = new Linklist();
        for (int i = 20; i <= 25; i++) {
            list.insertLast(i);
        }
        list.traverse();
        list.reverse2();
    }
}
