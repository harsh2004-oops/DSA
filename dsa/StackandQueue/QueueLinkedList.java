package StackandQueue;

public class QueueLinkedList {
    Node front, rear;

    void enqueue(int data) {
        Node newNode = new Node(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    int dequeue() {
        if (front == null) {
            System.out.println("Queue empty");
            return -1;
        }
        int val = front.data;
        front = front.next;
        if (front == null) rear = null;
        return val;
    }

    int front() {
        return front.data;
    }

    int rear() {
        return rear.data;
    }
}

// Time Complexity:o(1) for enqueue and dequeue operations
// Space Complexity:o(n) where n is the number of elements in the queue