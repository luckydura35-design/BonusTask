public class Edge {
    private Vertex initVertex;
    private Vertex destVertex;

    public Edge(Vertex initial, Vertex destination){
        initVertex = initial;
        destVertex = destination;
    }

    public Vertex getInitVertex(){
        return initVertex;
    }

    public Vertex getDestVertex(){
        return destVertex; 
    }

    @Override
    public String toString(){
        return initVertex + " -> " + destVertex;
    }
}