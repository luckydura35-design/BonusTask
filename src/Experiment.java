import java.util.Random;

public class Experiment {
    private int[] sizes = {10, 30, 100};
    private long[] bfsTimes;
    private long[] dfsTimes;

    public Experiment() {
        bfsTimes = new long[sizes.length];
        dfsTimes = new long[sizes.length];
    }

    public void runTraversals(Graph g, int index, boolean showOrder) {
        long start, end;

        start = System.nanoTime();
        if(showOrder) g.bfs(0);
        else g.bfsQuiet(0);
        end = System.nanoTime();
        bfsTimes[index] = end - start;

        start = System.nanoTime();
        if(showOrder) g.dfs(0);
        else g.dfsQuiet(0);
        end = System.nanoTime();
        dfsTimes[index] = end - start;
    }

    public void runMultipleTests() {
        for (int i = 0; i < sizes.length; i++) {
            int size = sizes[i];
            System.out.println("=== Testing graph with " + size + " vertices ===");

            Graph g = buildRandomGraph(size);
            boolean showOrder = (size<=10);
            if (showOrder) g.printGraph(); 
            runTraversals(g, i, showOrder);
        }
    }

    private Graph buildRandomGraph(int size) {
        Graph g = new Graph();
        Random rand = new Random(42);

        for (int i = 0; i < size; i++) {
            g.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size; i++) {
            int edgesPerVertex = 3;
            for (int j = 0; j < edgesPerVertex; j++) {
                int target = rand.nextInt(size);
                if (target != i) {
                    g.addEdge(i, target);
                }
            }
        }
        return g;
    }

    public void printResults() {
        System.out.println("\n========== RESULTS ==========");
        System.out.printf("%-12s %-15s %-15s%n", "Vertices", "BFS (ns)", "DFS (ns)");
        System.out.println("-----------------------------------------");
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%-12d %-15d %-15d%n", sizes[i], bfsTimes[i], dfsTimes[i]);
        }
    }
}