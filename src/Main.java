public class Main {
    public static void main(String[] args) {
        System.out.println();
        Experiment exp = new Experiment();
        exp.runMultipleTests();
        exp.printResults();

        System.out.println();
        Graph weightedGraph = new Graph();
        for (int i = 0; i < 5; i++) {
            weightedGraph.addVertex(new Vertex(i));
        }

        weightedGraph.addEdge(0, 1, 4);
        weightedGraph.addEdge(0, 2, 2);
        weightedGraph.addEdge(1, 2, 1);
        weightedGraph.addEdge(1, 3, 5);
        weightedGraph.addEdge(2, 3, 8);
        weightedGraph.addEdge(2, 4, 10);
        weightedGraph.addEdge(3, 4, 2);

        weightedGraph.printGraph();
        weightedGraph.dijkstra(0);
    }
}