package DataStructures.Linear;

public class Deque {
    Node head;
    Node tail;
    int size;
    public Deque(int value){
        Node node = new Node(value);
        this.head = node;
        this.tail = node;
        size = 1;
    }

    public void addFirst(int value){
        Node node = new Node(value);
        head.prev = node;
        node.next = head;
        head = node;
        size++;
    }

    public void addLast(int value){
        Node node = new Node(value);
        tail.next = node;
        node.prev = tail;
        tail = node;
        size++;
    }

    public void removeFirst(){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        if(size == 1){
            head = null;
            tail = null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    public void removeLast(){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        if(size == 1){
            head = null;
            tail = null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    public void peekFirst(){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        System.out.println("First value is: " + head.value);
    }

    public void peekLast(){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        System.out.println("Last value is: " + tail.value);
    }

    public void print(){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        Node aux = head;
        while(aux != null){
            System.out.println(aux.value);
            aux = aux.next;
        }
    }

    public static void main(String[] args) {
        Deque deque = new Deque(4);
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
        deque.addLast(8);
        deque.addLast(9);
        deque.print();
        deque.peekFirst();
        deque.peekLast();
        System.out.println("Removing now");
        deque.removeFirst();
        deque.removeLast();
        deque.removeLast();
        deque.print();
        deque.peekFirst();
        deque.peekLast();
    }
}
