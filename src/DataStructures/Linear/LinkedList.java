package DataStructures.Linear;

public class LinkedList {
    Node head;
    Node tail;
    int size;

    public LinkedList(int value){
        Node node = new Node(value);
        head = node;
        tail = node;
        tail.next = null;
        size = 1;
    }

    public void insertNode(int value){
        tail.next = new Node(value);
        tail = tail.next;
        tail.next = null;
        size++;
    }

    public void insertNodeAtIndex(int index, int value){
        if(index < 1 || size < index){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node aux = head;
        Node newNode = new Node(value);
        newNode.value = value;
        if(index == 1){
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }
        for(int i = 2; i < index; i++){
            aux = aux.next;
        }
        newNode.next = aux.next;
        aux.next = newNode;
        if(newNode.next == null) tail = newNode;
        size++;
    }

    public void setValueAtIndex(int index, int value){
        if(index < 1 || size < index){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node aux = head;
        for(int i = 1; i < index; i++){
            aux = aux.next;
        }
        aux.value = value;
    }

    public void searchForValue(int value){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }
        Node aux = head;
        for(int i = 1; i <= size+1; i++){
            if(aux.value == value){
                System.out.println("Found value in position " + i);
            }
            aux = aux.next;
        }
    }

    public void removeNodeByIndex(int index){
        if(index < 1 || size < index){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node aux = head;

        if(size == 1){
            tail = null;
            head = null;
        } else if (index == 1) {
            head = head.next;
        } else {
            for(int i = 2; i < index; i++){
                aux = aux.next;
            }
            aux.next = aux.next.next;
            if(aux.next == tail){
                tail = aux;
            }
        }
        size--;
    }

    public void removeNodeByValue(int delValue){
        if(size < 1){
            throw new IllegalStateException("The list is empty");
        }

        while(head != null && head.value == delValue){
            head = head.next;
            size--;
        }
        if(head == null){
            tail = null;
            return;
        }

        Node aux = head;
        while(aux.next != null){
            if(aux.next.value == delValue){
                aux.next = aux.next.next;
                size--;
            } else{
                aux = aux.next;
            }
        }
        tail = aux;
    }

    public int getValueAtIndex(int index){
        if(index < 1 || size < index){
            throw new ArrayIndexOutOfBoundsException("The index is out of range of the list");
        }
        Node aux = head;
        for(int i = 1; i < index; i++){
            aux = aux.next;
        }
        return aux.value;
    }

    public void printList(){
        Node i = head;
        int j = 1;
        do{
            System.out.println(j + " - " + i.value);
            i = i.next;
            j++;
        }
        while(i != null);
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList(8);
        /* Remove Node by Value
        list.insertNode(5);
        list.insertNode(5);
        list.insertNode(7);
        list.insertNode(5);
        list.insertNode(5);
        list.insertNode(2);
        list.insertNode(5);
        list.insertNode(9);
        list.insertNode(5);
        list.insertNode(5);
        list.printList();
        list.removeNodeByValue(5);
        list.printList();
        // Remove Node by Index
        list.insertNode(9);
        list.insertNode(5);
        list.insertNode(5);
        int n = 2;
        list.removeNodeByIndex(n);
        System.out.println("Removed index " + n);
        System.out.println(list.tail.value);
        list.printList();
        // Insert Node by Index
        */
        list.insertNode(5);
        list.insertNode(9);
        list.insertNode(5);
        list.printList();
        list.insertNodeAtIndex(1, 4);
        list.printList();
        System.out.println(list.getValueAtIndex(1));
        list.setValueAtIndex(1,1);
        list.printList();
        list.insertNodeAtIndex(5, 0);
        list.printList();
        //list.searchForValue(5);
    }
}
