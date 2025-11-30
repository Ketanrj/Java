public class DoubleLinkedList {
    private Node head;
    private int size;

    DoubleLinkedList(){
        this.head = null;
    }

    public void add(int value){
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        }else{
            Node current = head;
            newNode.next = head;
            current.prev = newNode;
            head = newNode;
        }
        }

    public void getHead(){
        if(head == null){
            System.out.println("null");
        }else{
            System.out.println(head.value);
        }
    }

    public void getlist(){
        if(head == null){
            System.out.println("null");
        }else{
            Node current = head;
            while(current != null){
                System.out.print(current.value+" ");
                current = current.next;
            }
        }
    }

    public void getListBackward(){
        Node current = head;
        if (current.next != null) {
           while(current.next != null) {
               current = current.next;
           }
           Node prev = current;
           while(prev != null){
            System.out.print(prev.value+" ");
            prev = prev.prev;
           }
        }
    }


    public class Node{
        Node prev;
        Node next;
        int value;

        Node(int value){
            this.value = value;
        }
    }
}


