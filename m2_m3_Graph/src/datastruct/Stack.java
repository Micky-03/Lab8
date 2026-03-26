package datastruct;

import datastruct.Graph_Algorithm.Vertex;;

public class Stack {
    private Node top;

    public Stack() {
        this.top = null;
    }

    public void push(Vertex data) {
        Node newNode = new Node(data);
        if (this.top == null) {
            newNode.setNext(null);
            this.top = newNode;
            return;
        } else {
            newNode.setNext(this.top);
            this.top = newNode;
        }
    }

    public void pop() {
        if (this.top == null) {
            System.out.println("Under flow");
            return;
        }
        this.top = this.top.getNext();
    }

    public Vertex peek() {
        if (this.top == null) {
            System.out.println("Under flow");
            return null;
        }
        Vertex topData = this.top.getData();
        return topData;
    }

    public boolean isEmpty() {
        if (this.top == null) {
            return true;
        } else {
            return false;
        }
    }
}
