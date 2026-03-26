package datastruct;

import datastruct.Graph_Algorithm.Vertex;

public class Queue {
    private Vertex[] items;
    private int front;
    private int rear;
    private int count;

    public Queue(int size) {
        this.items = new Vertex[size];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    public void enqueue(Vertex vertex) {
        if (count < items.length) {
            rear = (rear + 1) % items.length;
            items[rear] = vertex;
            count++;
        }
    }

    public Vertex dequeue() {
        if (count > 0) {
            Vertex vertex = items[front];
            front = (front + 1) % items.length;
            count--;
            return vertex;
        }
        return null;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
