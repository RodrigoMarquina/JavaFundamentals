package DataStructures.Linear;

public class Queue {
    Node head;
    Node tail;
    int size;

    public Queue(int value){
        Node node = new Node(value);
        this.head = node;
        this.tail = node;
        this.size = 1;
    }

    public void enqueue(int value){ //Adds a value to the queue
        Node node = new Node(value);
        tail.next = node;
        tail = node;
        size++;
    }

    public int dequeue() {
        if (head == null) {
            throw new IllegalStateException("The queue is empty");
        }
        Node aux = head;
        head = head.next;
        size--;
        return aux.value;
    }

    public int peek(){
        if (head == null) {
            throw new IllegalStateException("The queue is empty");
        }
        return head.value;
    }

    public void printQueue(){
        Node aux = head;
        while(aux != null){
            System.out.println(aux.value);
            aux = aux.next;
        }
    }

    public static void main(String[] args) {
        Queue queue = new Queue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.printQueue();
        System.out.println("Dequeued! " + queue.dequeue());
        System.out.println("Dequeued! " + queue.dequeue());
        System.out.println("Peeked! " + queue.peek());
        queue.printQueue();
    }
}
