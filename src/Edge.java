public class Edge {
    private Vertex initVertex;
    private Vertex destVertex;
    private int weight;

    public Edge(Vertex initial, Vertex destination, int weight){
        initVertex = initial;
        destVertex = destination;
        this.weight = weight;
    }

    public Edge(Vertex initial, Vertex destination){
        this(initial, destination, 1);
    }

    public Vertex getInitVertex(){
        return initVertex;
    }

    public Vertex getDestVertex(){
        return destVertex; 
    }

    public int getWeight(){
        return weight;
    }

    @Override
    public String toString(){
        return initVertex + " -> " + destVertex + " (" + weight + ")";
    }
}