public class Edge {
    private Vertex initialVertex;
    private Vertex destinationVertex;

    public Edge(Vertex initial, Vertex destination){
        initialVertex = initial;
        destinationVertex = destination;
    }

    public Vertex getInitialVertex(){
        return initialVertex;
    }

    public Vertex getDestinationVertex(){
        return destinationVertex; 
    }

    @Override
    public String toString(){
        return initialVertex + " -> " + destinationVertex;
    }
}