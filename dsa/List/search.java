package List;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}


public class search {
   Node head;
   
   void SearchElement(int key){

        //Empty List
        if(head==null){
            System.out.println("List is Empty");
            return;
        }

        Node temp=head;
        int position=1;

        while(temp!=null){
            if (temp.data==key){
                System.out.println("Element found at position : " + position);
                return;
            }
            temp=temp.next;
            position++;
        }
        System.out.println("Element not found in the List");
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

    public static void main(String[] args) {
        search list=new search();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);

        list.SearchElement(30); // Element found at position : 3
        list.SearchElement(60); // Element not found in the List
    }
}

//time complexity: O(n)
//space complexity: O(1)
