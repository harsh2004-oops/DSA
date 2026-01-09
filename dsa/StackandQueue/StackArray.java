package StackandQueue;

public class StackArray {
    int[]stack;
    int top;
    int size;

    StackArray(int size){
        this.size=size;
        stack=new int[size];
        top=-1;
    }

    boolean isEmpty(){
        return top==-1;
    }

    boolean isFull(){
        return top==size-1;
    }

    void push(int data){
        if(isFull()){
            System.out.println("Stack is full");
            return;
        }
        stack[++top]=data;
    }

    int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top--];
    }

    int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }
}

// Time Complexity:o(1) for push, pop, and peek operations
// Space Complexity:o(n) where n is the size of the stack