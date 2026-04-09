package DataStructures.Linear;

public class DoubleLinkedList {
    Node head;
    Node tail;
    int size;
    public DoubleLinkedList(int value){
        Node node = new Node(value);
        this.head = node;
        this.tail = node;
        head.prev = null;
        tail.next = null;
        size = 1;
    }

    public void appendEnd(int value){
        tail.next = new Node(value);
        tail.next.prev = tail;
        tail = tail.next;
        tail.next = null;
        size++;
    }

    public void appendStart(int value){
        head.prev = new Node(value);
        head.prev.next = head;
        head = head.prev;
        head.prev = null;
        size++;
    }

    public void insertAtIndex(int index, int value){
        if(index < 0 || index > size){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node node = new Node(value);
        Node aux = head;
        if(index == 1){
            head.prev = node;
            head.prev.next = head;
            head = head.prev;
            size++;
            return;
        }
        for(int i = 2; i < index; i++){
            aux = aux.next;
        }
        node.next = aux.next;
        node.prev = aux;
        aux.next.prev = node;
        aux.next = node;
        size++;
    }

    public void setValueAtIndex(int index, int value){
        if(index < 0 || index > size){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node aux = head;
        for(int i = 1; i < index; i++){
            aux = aux.next;
        }
        aux.value = value;
    }

    public void removeIndex(int index){
        if(index < 0 || index > size){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        if(size == 1){
            head = null;
            tail = null;
        } else if (index == 1) {
            head = head.next;
            head.prev = null;
        } else {
            Node aux = head;
            for(int i = 1; i < index; i++){
                aux = aux.next;
            }
            if(aux.next == null){
                tail = aux.prev;
                tail.next = null;
            }
            else{
                aux.prev.next = aux.next;
                aux.next.prev = aux.prev;
            }
        }
        size--;
    }

    public void removeValue(int value){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        while(head != null && head.value == value){
            head = head.next;
            head.prev = null;
            size--;
        }
        Node aux = head;
        while(aux != null){
            if(aux.value == value){
                if(aux.next == null){
                    tail = aux.prev;
                    tail.next = null;
                } else{
                    aux.prev.next = aux.next;
                    aux.next.prev = aux.prev;
                }
                size--;
            }
            aux = aux.next;
        }
    }

    public void searchValue(int value){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        Node aux = head;
        for(int i = 0; i < size; i++){
            if(aux.value == value){
                System.out.println("Found value in position " + (i+1));
            }
            aux = aux.next;
        }
    }

    public void getValue(int index){
        if(index < 0 || index > size){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node aux = head;
        for(int i = 1; i < index; i++){
            aux = aux.next;
        }
        System.out.println("Value in index " + index + " is " + aux.value);
    }

    public void printList(){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        Node aux = head;
        int i = 1;
        while(aux != null){
            System.out.println(i + " - " + aux.value);
            aux = aux.next;
            i++;
        }
    }

    public static void main(String[] args) {
        DoubleLinkedList list = new DoubleLinkedList(9);

        list.appendEnd(5);
        list.appendStart(2);
        //list.printDDL();
        list.insertAtIndex(3,1);
        list.setValueAtIndex(4,0);
        list.printList();
        list.searchValue(9);
        System.out.println(list.tail.prev.prev.value);
        list.removeIndex(4);
        list.printList();
        System.out.println(list.size);
        list.getValue(3);
        list.appendStart(1);
        list.appendEnd(1);
        list.appendEnd(1);
        list.printList();
        System.out.println("Remove 1s");
        list.removeValue(1);
        list.printList();

    }
}
