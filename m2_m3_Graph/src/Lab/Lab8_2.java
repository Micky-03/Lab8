package Lab;

import java.util.Scanner;
import datastruct.Graph_Algorithm;

public class Lab8_2 {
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
            graph.addEdge(parts[0], parts[1], Integer.parseInt(parts[2]));
        }

        String startPoint = sc.next();
        String endPoint = sc.next();

        graph.Dijkstra(startPoint, endPoint);

        sc.close();
    }
}
