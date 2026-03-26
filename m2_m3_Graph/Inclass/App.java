package Lab;

import datastruct.Graph;
import datastruct.GraphMat;

public class App {
    public static void main(String[] args) throws Exception {
        int n = 5;
        Graph g = new GraphMat();

        g.init(n);
        g.setEdge(0, 4, 9);
        g.setEdge(0, 2, 7);
        g.setEdge(2, 3, 1);
        g.setEdge(2, 1, 5);
        System.out.println(g);
    }
}
