package Lab;

import java.util.Scanner;

import datastruct.Graph;

public class Lab7_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph myGraph = new Graph();
        if (sc.hasNextLine()) {
            String temp = sc.nextLine();
            String[] vertices = temp.split("\\s+");
            for (String v : vertices) {
                if (!v.isEmpty()) {
                    myGraph.addVertex(v);
                }
            }
        }

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String src = sc.next();
            String des = sc.next();
            int weight = sc.nextInt();
            myGraph.addEdge(src, des, weight);
        }
        myGraph.printDegree();
    }
}
