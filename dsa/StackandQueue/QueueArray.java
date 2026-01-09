package StackandQueue;

public class QueueArray {
    int []queue;
    int front;
    int rear;
    int size;

    QueueArray(int size){
        this.size=size;
        queue=new int[size];
        front=-1;
        rear=-1;
    }

    boolean isEmpty(){
        return front==-1;
    }

    boolean isFull(){
        return rear==size-1;
    }

    void enqueue(int data){
        if(isFull()){
            System.out.println("Queue is full");
            return;
        }
        if(front==-1){
            front=0;
        }
        queue[++rear]=data;
    }

    int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        int dequeuedData=queue[front];
        front++;
        if(front>rear){
            front=-1;
            rear=-1;
        }
        return dequeuedData;
    }

    int front(){
        return queue[front];   
    }

    int rear(){
        return queue[rear];
    }
}

// Time Complexity:o(1) for enqueue and dequeue operations
// Space Complexity:o(n) where n is the size of the queue