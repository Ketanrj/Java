public class LinkedList {
    Node head;
    Node tail;
    int size;

    LinkedList(){
        this.head = null;
    }

    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }else{
            while(tail.next != null){
                tail = tail.next;
            }
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void insertAtK(int k, int value){
        if(k == 1){
            add(value);
        }else{
            Node newNode = new Node(value);
            Node current = head;
            for (int i = 1; i < k-1; i++) {
                current = current.next;
            }
            if(current == tail){
                newNode.next = current.next;
                current.next = newNode;
                tail = newNode;
            }else{
                newNode.next = current.next;
                current.next = newNode;
            }
        }
        size++;
    }

    public void insertAtEnd(int value){
        if(head == null){
            add(value);
        }else{
            Node newNode = new Node(value);
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public int getTail(){
        return this.tail.getData();
    }

    public int getHead(){
        if(head != null){
            return head.data;
        }else{
            return -1;
        }
    }

    public void getList(){
        Node current;
        current = head;
        while(current != null){
            System.out.print(current.getData()+"->");
            current = current.next;
        }
        System.out.println();
    }

    public void getSize(){
        System.out.println("size is: "+size);
    }



    public static class Node{
        int data;
        Node next;

        Node(int Data){
            this.data = Data;
            this.next = null;
        }

        public void setData(int Data){
            this.data = Data;
        }

        public int getData(){
            return data;
        }

        public void setNext(Node node){
            this.next = node;
        }

        public Node getNext(){
            return next;
        }

    }
}

