package StackandQueue;

class Node{

    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class StackLinkedList {
    Node top;

    void push(int data){
        Node newNode=new Node(data);
        if(top==null){
            top=newNode;
            return;
        }
        newNode.next=top;
        top=newNode;
    }

    int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        int poppedData=top.data;
        top=top.next;
        return poppedData;
    }

    int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }
    boolean isEmpty(){
        return top==null;
    }
}
// Time Complexity:o(1) for push, pop, and peek operations
// Space Complexity:o(n) where n is the number of elements in the stack