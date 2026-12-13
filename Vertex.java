import java.util.ArrayList;

public class Vertex{
    public String name;
    public ArrayList<String> items;

    public Vertex(String name){
        this.name = name;
        this.items = new ArrayList<>();
    }
}