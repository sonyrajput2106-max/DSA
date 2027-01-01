package LinkedList;

public class DoublyLinkedList {

    static class Node{
        int data;
        Node previous;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
            this.previous = null;
        }
    }
    //data members
    private Node head;
    private Node tail;
    private int size;

    //constructor
    DoublyLinkedList(){
        this.head = null;
        this.tail = null;
        this.size=0;
    }


    //....INSERTION......
    public void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next =head;
            head.previous = newNode;
            head = newNode;
        }
        size++;
    }

    public void insertAtTail(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void  insertAtPosition(int position,int data) {
        if (position < 1 || position > size + 1) {
            //not possible
            System.out.println("Insertion is not possible at this position");
            return;
        }
        if (position == 1) {
            insertAtHead(data);
            return;
        }
        if (position == size + 1) {
            insertAtTail(data);
            return;
        }

        Node temp = head;

        for(int i = 1 ; i<=position-2;i++){
            temp = temp.next;
        }

        Node prevNode = temp;
        Node nextNode = prevNode.next;
        Node currNode = new Node(data);

        //now change links
        currNode.previous = prevNode;
        prevNode.next = currNode;
        currNode.next = nextNode;
        nextNode.previous = currNode;

        size++;
    }


    public void printBackward(){
        Node temp = tail;
        while(temp!= null){
            System.out.println("<-" + temp.data);
            temp= temp.previous;
        }
        System.out.println();
    }


    //......SEARCHING...........
    public boolean search(int target){
        if (head == null){
            System.out.println("No node found");
            return false;
        }
        Node temp= head;
        while(head != null){
            if (temp.data == target){
                return true;
            }
            else{
                temp = temp.next;
            }
        }
        return false;
    }


    //.......UPDATION........


    //......DELETION......
    public void deleteHead(){
        if (head == null){
            System.out.println("linked list is empty");
            return;
        }
        //single node
        if (head == tail){
            head = null;
            tail = null;
            size--;
            return;
        }

        //main logic
        head = head.next;
        head.previous = null;

        size--;
    }

    public void deleteTail(){
        if (head == null){
            System.out.println("ll is empty");
            return;
        }

        //check for single node
        if(head == tail){
            head = null;
            tail = null;
            size = 0;
            return;
        }

        Node currNode = tail;
        Node prevNode = tail.previous;

        //link change
        prevNode.next = null;
        currNode.previous = null;

        tail= prevNode;
        size--;

    }


    public void deleteAtPosition(int position){
        if (position < 1 || position > size+1){
            System.out.println("invalid positions");
            return;
        }
        if (position ==1){
            deleteHead();
            return;
        }

        if (position == size){
            deleteTail();
            return;
        }

        //reach that position
        Node currNode = head;
        for (int i =1; i<=position-1;i++){
            currNode = currNode.next;
        }

        Node prevNode = currNode.previous;
        Node nextNode = currNode.next;

        //change links
        prevNode.next = nextNode;
        nextNode.previous = prevNode;
        currNode.previous = null;
        currNode.next= null;

        size--;
    }



    public void printList(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data+ "->");
            temp = temp.next;
        }
        System.out.println();
    }


    static void main(){
DoublyLinkedList myList = new DoublyLinkedList();


myList.insertAtHead(10);
myList.printList();

        myList.insertAtHead(20);
        myList.printList();

        myList.insertAtHead(30);
        myList.printList();

        myList.insertAtHead(40);
        myList.printList();


        myList.insertAtTail(50);
        myList.printList();

        myList.insertAtTail(60);
        myList.printList();

        myList.insertAtTail(70);
        myList.printList();

        myList.insertAtPosition(3,100);
        myList.printList();

        myList.printBackward();
//        myList.deleteAtTail();
    }
}
