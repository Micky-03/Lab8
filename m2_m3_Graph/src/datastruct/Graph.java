package datastruct;

public class Graph {
    private int nVertices;
    private int nEdge;
    private Vertex vertexList;

    public Graph() {

    }

    class Vertex {
        private String name;
        private Vertex next;
        private Edge edgeList;
    }

    class Edge {
        private Vertex source;
        private Vertex destination;
        private int weight;
        private Edge next;
    }

    public void addVertex(String name) {
        Vertex newVertex = new Vertex();
        if (vertexList == null) {
            vertexList = newVertex;
            newVertex.name = name;
        } else {
            Vertex temp = vertexList;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newVertex;
            newVertex.name = name;
        }
        nVertices++;
    }

    public void addEdge(String source, String destination, int weight) {
        Vertex src = findVertex(source);
        Vertex des = findVertex(destination);

        Edge newEdge = new Edge();
        newEdge.destination = des;
        newEdge.weight = weight;
        if (src.edgeList == null) {
            src.edgeList = newEdge;
        } else {
            Edge temp = src.edgeList;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newEdge;
        }
    }

    public Vertex findVertex(String name) {
        Vertex temp = vertexList;
        while (temp != null) {
            if (temp.name.equals(name))
                return temp;
            temp = temp.next;
        }
        return null;
    }

    public void printGraph() {
        Vertex temp = vertexList;
        while (temp != null) {
            Edge tempEd = temp.edgeList;
            System.out.print(temp.name);
            if (temp.edgeList == null)
                System.out.print(" -> none");
            while (tempEd != null) {
                System.out.print(" -> " + tempEd.destination.name + "(" + tempEd.weight + ")");
                tempEd = tempEd.next;
            }
            System.out.println();
            temp = temp.next;
        }
    }

    public void printDegree() {
        Vertex temp = vertexList;
        while (temp != null) {
            int outDegree = 0;
            int weight = 0;
            Edge tempEd = temp.edgeList;
            while (tempEd != null) {
                outDegree++;
                weight += tempEd.weight;
                tempEd = tempEd.next;
            }

            int inDegree = 0;
            Vertex tempV = vertexList;
            while (tempV != null) {
                Edge tempE = tempV.edgeList;
                while (tempE != null) {
                    if (tempE.destination == temp) {
                        inDegree++;
                        weight += tempE.weight;
                    }
                    tempE = tempE.next;
                }
                tempV = tempV.next;
            }
            System.out.println(outDegree + " " + inDegree + " " + weight);
            temp = temp.next;
        }
    }
}
