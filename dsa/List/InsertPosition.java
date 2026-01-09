package List;

class Node {
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

class InsertPosition{
    Node head;

    void InsertAtPosition(int data,int position){
        Node newnode = new Node(data);

        //invalid position
        if (position<=0){
            System.out.println("Invalid position");
            return;
        }

        //insert at beginning 
        if (position==1){
            newnode.next=head;
            head= newnode;
            return;
        }

        Node temp = head;

        //Move to (position-1)
        for(int i =1; i<position-1;i++){
            if(temp==null){
                System.out.println("Poisition out of bounds");
                return;
            }
            temp=temp.next;
        }
         //Insert node
         newnode.next = temp.next;
        temp.next = newnode;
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
        InsertPosition list = new InsertPosition();{
            list.InsertAtPosition(10,1);
            list.InsertAtPosition(20,2);
            list.InsertAtPosition(15,2);
            list.display();
        }

    }

    }

//Time Complexity: O(n)
//Space Complexity: O(1)