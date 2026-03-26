package Lab;

import java.util.Scanner;
import datastruct.Graph_Algorithm;

public class Lab8_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph_Algorithm graph = new Graph_Algorithm();
        String firstLine = sc.nextLine();
        String[] vertices = firstLine.split(" ");
        for (String v : vertices) {
            graph.addVertex(v);
        }

        int ne = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < ne; i++) {
            String edgeLine = sc.nextLine();
            String[] parts = edgeLine.split(" ");
            graph.addEdge(parts[0], parts[1], 0);
        }

        String startNode = sc.nextLine();

        graph.DFS(startNode);
        graph.BFS(startNode);

        sc.close();
    }
}
