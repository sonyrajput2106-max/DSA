package LinkedList;

public class SinglyLinkedList {

    static class Node{
        int data;
        Node next;
        //constructor
        Node(int data){
            this.data= data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    //constructor
    public SinglyLinkedList(){
        this.head= null;
        this.tail = null;
        this.size = 0;
    }


    //.................INSERTION.........

    //INSERT AT HEAD
    public void insertAtHead(int data){
        Node newNode = new Node(data);
        //if linked list is empty
        if (head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        //increase the size by one
        size++;
    }


    //INSERT AT TAIL
    public void insertAtTail(int data){
        Node newNode = new Node(data);
        //if LL is empty
        if (head == null && tail == null){
            head = newNode;
            tail = newNode;

        }
        else{
             tail.next = newNode;
             tail = newNode;
        }
        size++;
    }

    //INSERT AT POSITION
    public void  insertAtPosition(int position,int data){
        if (position <1 || position > size+1){
         //not possible
            System.out.println("Insertion is not possiblle at this position");
            return;
        }
        if (position == 1){
            insertAtHead(data);
            return;
        }
        if (position == size+1){
            insertAtTail(data);
            return;
        }
//        middle m kahin pr place krna ho to
        Node prevNode = head;
        //move prevNode by (position-2( steps tp reach the destined node
        for (int i =1; i <= position-2; i++){
            prevNode = prevNode.next;
        }

        Node newNode = new Node(data);

        newNode.next = prevNode.next;
        prevNode.next = newNode;
        size++;
    }


    //.........TRAVERSAL..........

    public void printList(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data+ "->");
            temp = temp.next;
        }
        System.out.println();
    }


    //.........Utility functions..........

    public  int getSize(){
        return  size;
    }

    public boolean isEmpty(){
        return head== null;
    }

    public int getHead(){
        if (head == null){
            return -1;
        }
        else{
            return head.data;
        }
    }

    public int getTail(){
        if (tail == null){
            return -1;
        }
        else{
            return tail.data;
        }
    }

    public void clear(){
        head = null;
        tail = null;
        size = 0;
    }



//    .........SEARCHING.........
    public boolean search(int target){
        Node temp = head;
        while(temp != null){
            if(temp.data == target){
                return true;
            }
            else{
                temp = temp.next;
            }
        }
        return false;
    }




// returns 1 -based positon
    public int findPosition(int target){
     Node temp = head;
     int position = 1;
     while(temp!= null){
         if(temp.data == target){
             return position;
         }
         else{
             temp = temp.next;
             position++;
         }
     }
     return -1;
    }



    //..........UPDATING..........
    public void updateAtPositon(int position, int newData){
        if (position <1 || position > size+1){
            System.out.println("Invalid position given in input");
            return;
        }
        Node temp = head;

        for(int i =1; i<=position-1; i++){
            temp = temp.next;
        }
        temp.data = newData;
    }


    //Update first occurance of value
    public boolean updateValue(int oldValue , int newValue){
    Node temp = head;
    while(temp != null){
        if(temp.data == oldValue){
            temp.data = newValue;
            return true;
        }

        temp = temp.next;
    }
    return false;
    }


//    ..........DELETION..........
public void deleteHead(){
        if (head == null){
            System.out.println("linked list is empty");
            return;
        }

        head = head.next;
        size--;

        //check
    if (head == null){
        tail = null;
    }
}

//delete last node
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

        //for normal >1 length ll
        Node temp= head ;
        for(int i =1; i<=size-2;i++){
            temp = temp.next;
        }

        temp.next = null;
        tail = temp;

        size--;
    }


    //delete at position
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

        Node prev = head;
        for (int i =1; i<=position;i++){
            prev = prev.next;
        }
        Node curr = prev.next;
        Node forward = curr.next;

        prev.next = forward;
        curr.next = null;

        size--;
    }


public int middle(){
        Node slow = head;
        Node fast = head;

        while(fast != null){
            fast = fast.next;
            if(fast != null){
                fast = fast.next;
                slow = slow.next;
            }
        }
        return slow.data;

}


    static void main() {
SinglyLinkedList  mylist = new SinglyLinkedList();
//if (mylist.isEmpty()){
//    System.out.println("List is empty");
//}

        System.out.println("Size of list : " + mylist.getSize());
   mylist.insertAtHead(10);
   mylist.printList();

        mylist.insertAtHead(20);
        mylist.printList();

        mylist.insertAtHead(30);
        mylist.printList();

        mylist.insertAtTail(100);
        mylist.printList();

        mylist.insertAtTail(110); 
        mylist.printList();

        mylist.insertAtTail(120);
        mylist.printList();


        mylist.insertAtPosition(1,22);
        mylist.printList();

        mylist.insertAtPosition(5,220);
        mylist.printList();

        System.out.println("middle is :" +mylist.middle());




//        System.out.println(mylist.getHead());
//        System.out.println(mylist.getTail());
//        System.out.println(mylist.getSize());
//
//        System.out.println("Found or not: " + mylist.search(200));
//        System.out.println("Position of 200 is:" + mylist.findPosition(200));
//        mylist.updateAtPositon(3,3);


        //this is just a comment
    }
}
