import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.Set;
import java.util.HashSet;
import java.util.LinkedList;

public class Graph{
    private HashMap<Vertex, ArrayList<Edge>> adjacencyList;

    public Graph(){
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(Vertex v){
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(int from, int to){
        addEdge(from, to, 1);
    }

    public void addEdge(int from, int to, int weight){
        Vertex init = findVertex(from);
        Vertex dest = findVertex(to);

        if (init == null || dest == null){
            System.out.println("System couldnt find these Vertexes");
            return;
        }

        adjacencyList.get(init).add(new Edge(init, dest, weight));
        adjacencyList.get(dest).add(new Edge(dest, init, weight));
    }

    private Vertex findVertex(int id){
        for(Vertex v : adjacencyList.keySet()){
            if(v.getId() == id){
                return v;
            }
        }
        return null;
    }

    public void printGraph(){
        for(Vertex v: adjacencyList.keySet()){
            System.out.print(v + " -> ");
            for (Edge edge : adjacencyList.get(v)){
                System.out.print(edge.getDestVertex() + "(" + edge.getWeight() + ") ");
            }
            System.out.println();
        }
    }

    public void bfsQuiet(int startId){
        Vertex start = findVertex(startId);
        if (start == null){
            System.out.println("System couldnt find a Vertex");
            return;
        }

        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while(!queue.isEmpty()){
            Vertex current = queue.poll();
            for (Edge edge : adjacencyList.get(current)){
                Vertex neighbour = edge.getDestVertex();
                if(!visited.contains(neighbour)){
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
    }

    public void bfs (int startId){
        Vertex start = findVertex(startId);
        if(start == null){
            System.out.println("System couldnt find a Vertex");
            return;
        }
        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.print("BFS from " + start + ": ");
        while (!queue.isEmpty()){
            Vertex current = queue.poll();
            System.out.print(current + " ");
            
            for(Edge edge : adjacencyList.get(current)){
                Vertex neighbour = edge.getDestVertex();
                if(!visited.contains(neighbour)){
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
        System.out.println();
    }

    public void dfs (int startId){
        Vertex start = findVertex(startId);
        if(start == null){
            System.out.println("System couldnt find a Vertex");
            return;
        }

        Set<Vertex> visited = new HashSet<>();
        System.out.print("DFS from " + start + ": ");
        dfsHelper(start, visited);
        System.out.println();
    }

    private void dfsHelper(Vertex current, Set<Vertex> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (Edge edge : adjacencyList.get(current)) {
            Vertex neighbor = edge.getDestVertex();
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    public void dfsQuiet (int startId){
        Vertex start = findVertex(startId);
        if(start == null){
            System.out.println("System couldnt find a Vertex");
            return;
        }

        Set<Vertex> visited = new HashSet<>();
        dfsQuietHelper(start, visited);
    }

    private void dfsQuietHelper(Vertex current, Set<Vertex> visited) {
        visited.add(current);
        for (Edge edge : adjacencyList.get(current)) {
            Vertex neighbor = edge.getDestVertex();
            if (!visited.contains(neighbor)) {
                dfsQuietHelper(neighbor, visited);
            }
        }
    }

    public void dijkstra(int startId){
        Vertex start = findVertex(startId);
        if (start == null) {
            System.out.println("System couldnt find a Vertex");
            return;
        }

        HashMap<Vertex, Integer> dist = new HashMap<>();
        HashSet<Vertex> visited = new HashSet<>();

        for (Vertex v : adjacencyList.keySet()) {
            dist.put(v, Integer.MAX_VALUE);
        }
        dist.put(start, 0);

        int n = adjacencyList.size();

        for (int i = 0; i < n; i++) {
            Vertex u = null;
            int minDistance = Integer.MAX_VALUE;

            for (Vertex v : adjacencyList.keySet()) {
                if (!visited.contains(v) && dist.get(v) <= minDistance) {
                    minDistance = dist.get(v);
                    u = v;
                }
            }

            if (u == null) break;

            visited.add(u);

            for (Edge edge : adjacencyList.get(u)) {
                Vertex v = edge.getDestVertex();
                int weight = edge.getWeight();

                if (!visited.contains(v)) {
                    int currentDistU = dist.get(u);
                    if (currentDistU != Integer.MAX_VALUE && currentDistU + weight < dist.get(v)) {
                        dist.put(v, currentDistU + weight);
                    }
                }
            }
        }

        System.out.println("Shortest distances from starting vertex " + start + ":");
        for (Vertex v : adjacencyList.keySet()) {
            int distance = dist.get(v);
            String distStr = (distance == Integer.MAX_VALUE) ? "INF" : String.valueOf(distance);
            System.out.println("To node " + v + ": " + distStr);
        }
    }
}