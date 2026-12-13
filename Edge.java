
public class Edge{
    public Vertex source;
    public Vertex destination;
    public String label;

    public Edge(Vertex source, Vertex destination, String label){
        this.source = source;
        this.destination = destination;
        this.label = label;
    }
}