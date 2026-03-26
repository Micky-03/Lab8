package datastruct;

import datastruct.Graph_Algorithm.Vertex;

public class Node {
    private Vertex data;
    private Node next;

    public Node(Vertex data) {
        this.data = data;
        this.next = null;
    }

    public Vertex getData() {
        return this.data;
    }

    public void setData(Vertex data) {
        this.data = data;
    }

    public Node getNext() {
        return this.next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
