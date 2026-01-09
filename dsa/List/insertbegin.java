package List;

class Node{
    int data;
    Node next;

    Node(int data){

        this.data=data;
        this.next=null;
    }
}

class insertbegin{
    Node head;

    //insert at begining
    void insertAtBegining(int data){
        Node newnode = new Node(data);
        newnode.next=head;
        head = newnode;
    }

    //print linked list
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp =temp.next;
        }
        System.out.println("null");
    }
  public static void main(String[] args) {
      insertbegin list = new insertbegin();
      list.insertAtBegining(10);
      list.insertAtBegining(20);
      list.insertAtBegining(30);
      list.display();
  }

}

// Time complexity = o(1)
//space complixity = o(1)   