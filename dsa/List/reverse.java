package List;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class reverse {
    Node head;

    void reverseList(){

        Node prev=null;
        Node current=head;
        Node next=null;

        while(current!=null){
            next=current.next;
            current.next=prev; 
            prev=current;      
            current=next;     
        }
        head=prev; 
    }

    //insert element at end
    void insertAtEnd(int data){
        Node newNode=new Node(data);

        if(head==null){
            head=newNode;
            return;
        }

        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
    }

    //display list elements
    void displayList(){
        if(head==null){
            System.out.println("List is Empty");
            return;
        }

        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        reverse list=new reverse();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);

        System.out.println("Original List:");
        list.displayList();

        list.reverseList();

        System.out.println("Reversed List:");
        list.displayList();
    }
}

//time complexity: O(n)
//space complexity: O(1)