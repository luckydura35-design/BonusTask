import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.Set;
import java.util.HashSet;
import java.util.LinkedList;

public class Graph{
    private HashMap<Vertex, ArrayList<Vertex>> adjacencyList;

    public Graph(){
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(Vertex v){
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(int from, int to){
        Vertex init = findVertex(from);
        Vertex dest = findVertex(to);

        if (init == null || dest == null){
            System.out.println("System couldnt find these Vertexes");
            return;
        }

        adjacencyList.get(init).add(dest);
        adjacencyList.get(dest).add(init);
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
            for (Vertex neighbour : adjacencyList.get(v)){
                System.out.print(neighbour + " ");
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
            for (Vertex neighbour: adjacencyList.get(current)){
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

        System.out.print("BFS from " + start + ":");
        while (!queue.isEmpty()){
            Vertex current = queue.poll();
            System.out.print(current + " ");
            
            for(Vertex neighbour : adjacencyList.get(current)){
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
        dfsLoudHelper(start, visited);
        System.out.println();
    }
    private void dfsLoudHelper(Vertex current, Set<Vertex> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (Vertex neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsLoudHelper(neighbor, visited);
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
        for (Vertex neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsQuietHelper(neighbor, visited);
            }
        }
    }
}