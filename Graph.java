import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;

public class Graph{
    //graph is an arraylist of entries where their key is the vertex and their value is an array list of that vertex's edges
    public ArrayList<SimpleEntry<Vertex, ArrayList<Edge>>> graph;

    public Graph(){
        this.graph = new ArrayList<>();
    }
    public void addVertex(Vertex vertex){
        //i think this should create an empty list of edges for this new vertex 
        ArrayList<Edge> emptyEdges = new ArrayList<Edge>();
        //all things added to the graph array list are simple entries with key vertex and value edge list so should add like this 
        SimpleEntry<Vertex, ArrayList<Edge>> entry = new SimpleEntry<>(vertex, emptyEdges);
        graph.add(entry);
    }

    public void addEdge(Vertex source, Vertex destination, String label){
        Edge newEdge = new Edge(source, destination, label);
        for (SimpleEntry<Vertex, ArrayList<Edge>> entry : graph){
            if (entry.getKey().equals(source)){
                entry.getValue().add(newEdge);
            }
        }
    }


    public SimpleEntry<Vertex, ArrayList<Edge>> get(int index){
        return graph.get(index);
    }

    


    public ArrayList<Vertex> findItem(String item){
        ArrayList<Vertex> matches = new ArrayList<>();
        for (SimpleEntry<Vertex, ArrayList<Edge>> entry : graph){
            ArrayList<String> entryItems = entry.getKey().items;
            for(String thisString: entryItems){
                if (thisString.equalsIgnoreCase(item)){
                    matches.add(entry.getKey());
                }
            }
        }
        return matches;
    }

    public Vertex findVertex(String vName){
        for (SimpleEntry<Vertex, ArrayList<Edge>> entry : graph){
            if(entry.getKey().name.equals(vName)){
                return entry.getKey();
            }
            
        }
        return null; 
    }

    public int findVertexInd(Vertex vertex){
        //if a Vertex exists return its index
        for (SimpleEntry<Vertex, ArrayList<Edge>> entry : graph){
            if (entry.getKey().equals(vertex)){
                return graph.indexOf(entry);
            }
        }
        //if the vertex doesnt exist it will return null
        return -208;
    }
    public boolean findIfEdge(Vertex source, Vertex destination){
        //if an Edge exists this will return true
        for (SimpleEntry<Vertex, ArrayList<Edge>> entry : graph){
            ArrayList<Edge> entryEdges = entry.getValue();
            for (Edge edge : entryEdges){
                if (edge.source.equals(source) && edge.destination.equals(destination)){
                    return true;
                }
            }
        }
        return false; 
    }

    public ArrayList<Edge> returnEdges(Vertex vertex){
        //if vertex exists this will find its vertex in order to return its edges
        int index = findVertexInd(vertex);
        if(index!= (-208)){
            ArrayList<Edge> edgeList = graph.get(index).getValue();
            return edgeList;
        }
        return null;
    }

     public String findEdgeLabel(Vertex source, Vertex destination){
        //if an Edge exists return its label
        for (SimpleEntry<Vertex, ArrayList<Edge>> entry : graph){
            ArrayList<Edge> entryEdges = entry.getValue();
            for (Edge edge : entryEdges){
                if (edge.source.equals(source) && edge.destination.equals(destination)){
                    return edge.label;
                }
            }
        }
        return null; 
    }
}