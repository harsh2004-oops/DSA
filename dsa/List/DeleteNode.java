package List;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class DeleteNode {
   Node head;
   
   // Insert at position
    void insertAtPosition(int data, int position) {
        Node newNode = new Node(data);

        if (position <= 0) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;
        for (int i = 1; i < position - 1; i++) {
            if (temp == null) {
                System.out.println("Position out of bounds");
                return;
            }
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

   //Delete At position
   void deleteAtPosition(int position){

    //invalid position
    if(position<=0){
        System.out.println("Invalid position");
        return;
    }

    //Empty list
    if(head==null){
        System.out.println("list is empty");
        return;
    }

    //Delete first node
    if(position==1){
        head=head.next;
        return;
    }
    Node temp = head;

    //move to position-1
      for(int i =1; i<position-1;i++){
            if(temp==null){
                System.out.println("Poisition out of bounds");
                return;
            }
            temp=temp.next;
        }
         //if node to delete dosenot exit
         if(temp.next==null){
            System.out.println("position out of bounds");
            return;
         }

         //delete node
         temp.next =temp.next.next;
    }
   void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[]args){
        DeleteNode list = new DeleteNode();
            list.insertAtPosition(10,1);
            list.insertAtPosition(20,2);
            list.insertAtPosition(15,3);
            list.display();

            list.deleteAtPosition(2);
            list.display();

        }

    }

//Space Complexity = O(1)
//Time Complexity = O(n)