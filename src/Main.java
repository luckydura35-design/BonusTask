public class Main{
    public void main(String[] args){
        Vertex v1 = new Vertex(0);
        Vertex v2 = new Vertex(3);
        Edge e = new Edge(v1, v2);

        System.out.println(e);
        System.out.println(e.getDestinationVertex());
        System.out.println(e.getInitialVertex());
    }
}