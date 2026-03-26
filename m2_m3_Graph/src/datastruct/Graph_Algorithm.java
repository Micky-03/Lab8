package datastruct;

public class Graph_Algorithm {
    private int nVertices;
    private int nEdge;
    private Vertex vertexList;

    public Graph_Algorithm() {

    }

    public static class Vertex {
        private String name;
        private Vertex next;
        private Edge edgeList;
        private boolean visited;
        public int dist;
        public Vertex previous;
    }

    public static class Edge {
        private Vertex source;
        private Vertex destination;
        private int weight;
        private Edge next;
    }

    public void addVertex(String name) {
        Vertex newVertex = new Vertex();
        newVertex.name = name;
        if (vertexList == null || vertexList.name.compareTo(name) > 0) {
            newVertex.next = vertexList;
            vertexList = newVertex;
        } else {
            Vertex temp = vertexList;
            while (temp.next != null && temp.next.name.compareTo(name) < 0) {
                temp = temp.next;
            }
            newVertex.next = temp.next;
            temp.next = newVertex;
        }
        nVertices++;
    }

    public void addEdge(String source, String destination, int weight) {
        Vertex src = findVertex(source);
        Vertex des = findVertex(destination);

        Edge newEdge = new Edge();
        newEdge.destination = des;
        newEdge.weight = weight;

        if (src.edgeList == null || src.edgeList.destination.name.compareTo(destination) > 0) {
            newEdge.next = src.edgeList;
            src.edgeList = newEdge;
        } else {
            Edge temp = src.edgeList;
            while (temp.next != null && temp.next.destination.name.compareTo(destination) < 0) {
                temp = temp.next;
            }
            newEdge.next = temp.next;
            temp.next = newEdge;
        }
        nEdge++;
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

    public void DFS(String startName) {
        Vertex tempV = vertexList;
        while (tempV != null) {
            tempV.visited = false;
            tempV = tempV.next;
        }
        Vertex startNode = findVertex(startName);
        if (startNode != null) {
            dfsRecursive(startNode);
        }
        System.out.println();
    }

    private void dfsRecursive(Vertex v) {
        v.visited = true;
        System.out.print(v.name + " ");

        Edge e = v.edgeList;
        while (e != null) {

            if (!e.destination.visited) {
                dfsRecursive(e.destination);
            }
            e = e.next;
        }
    }

    public void BFS(String startName) {
        if (vertexList == null)
            return;

        Vertex tempV = vertexList;
        while (tempV != null) {
            tempV.visited = false;
            tempV = tempV.next;
        }

        Vertex startNode = findVertex(startName);
        if (startNode == null)
            return;

        Queue queue = new Queue(nVertices);
        startNode.visited = true;
        System.out.print(startNode.name + " ");
        queue.enqueue(startNode);

        while (!queue.isEmpty()) {
            Vertex current = queue.dequeue();
            Edge e = current.edgeList;
            while (e != null) {
                if (!e.destination.visited) {
                    e.destination.visited = true;
                    System.out.print(e.destination.name + " ");
                    queue.enqueue(e.destination);
                }
                e = e.next;
            }
        }
        System.out.println();
    }

    public void Dijkstra(String startName, String endName) {
        Vertex tempV = vertexList;
        while (tempV != null) {
            tempV.dist = Integer.MAX_VALUE;
            tempV.visited = false;
            tempV.previous = null;
            tempV = tempV.next;
        }

        Vertex startNode = findVertex(startName);
        Vertex endNode = findVertex(endName);
        if (startNode == null || endNode == null)
            return;

        startNode.dist = 0;

        for (int i = 0; i < nVertices; i++) {
            Vertex u = null;
            Vertex curr = vertexList;
            while (curr != null) {
                if (!curr.visited && (u == null || curr.dist < u.dist)) {
                    u = curr;
                }
                curr = curr.next;
            }

            if (u == null || u.dist == Integer.MAX_VALUE)
                break;
            u.visited = true;
            Edge e = u.edgeList;
            while (e != null) {
                Vertex v = e.destination;
                if (!v.visited) {
                    int newDist = u.dist + e.weight;
                    if (newDist < v.dist) {
                        v.dist = newDist;
                        v.previous = u;
                    }
                }
                e = e.next;
            }
        }

        printShortestPath(endNode);
        System.out.println(endNode.dist);
    }

    private void printShortestPath(Vertex endNode) {
        if (endNode == null || endNode.dist == Integer.MAX_VALUE)
            return;

        java.util.Stack<String> pathStack = new java.util.Stack<>();
        Vertex temp = endNode;
        while (temp != null) {
            pathStack.push(temp.name);
            temp = temp.previous;
        }

        while (!pathStack.isEmpty()) {
            System.out.print(pathStack.pop() + (pathStack.size() > 0 ? " " : ""));
        }
        System.out.println();
    }
}
