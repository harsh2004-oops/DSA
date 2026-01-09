package List;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next=null;
    }
}
public class InsertEnd {
   Node head;

   //inser at end
   void insertAtEnd(int data){
      Node newnode = new Node(data);
       //empty node 
        if(head==null){
            head=newnode;
            return;
        }
     //list not empty
    Node temp=head;
    while(temp.next!=null){
        temp=temp.next;
    }
   
    temp.next = newnode;
   }
   
   void display(){
    Node temp = head;
    while(temp!= null){
        System.out.println(temp.data+" ");
        temp =temp.next;
    }

    System.out.println("null");
   }
   
    public static void main(String[]args){
        InsertEnd list =new InsertEnd();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.display();
    }
}
// Time complexity = o(n)
//space complixity = o(1)   