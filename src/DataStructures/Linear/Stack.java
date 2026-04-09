package DataStructures.Linear;

public class Stack {
    Node head;
    int size;

    public Stack(int value){
        this.head = new Node(value);
        this.size = 1;
    }

    public void push(int value){
        Node node = new Node(value);
        if(head != null) {
            node.next = head;
        }
        head = node;
        size++;
    }

    public void pop(){
        if(head == null){
            throw new IllegalStateException("The stack is empty");
        }
        head = head.next;
        size--;
    }

    public void peek(){
        if(head == null){
            throw new IllegalStateException("The stack is empty");
        }
        System.out.println(head.value);
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void printStack(){
        Node aux = head;
        while(aux != null){
            System.out.println(aux.value);
            aux = aux.next;
        }
    }

    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(8);
        stack.push(7);
        stack.printStack();
        stack.pop();
        stack.printStack();
        stack.peek();
        System.out.println(stack.isEmpty());
    }
}
