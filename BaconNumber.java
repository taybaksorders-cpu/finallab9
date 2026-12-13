
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;

public class BaconNumber {
    public Set<String> actors;
    public Set<String> movies;
    //map of every actor with a list of their movies
    Map<String, List<String>> actorMap;
    Map<String, List<String>> movieMap;

    public BaconNumber() {
        this.actors = new HashSet<String>();
        this.movies = new HashSet<String>();
        this.actorMap = new HashMap<String, List<String>>();
        this.movieMap = new HashMap<String, List<String>>();
    }

    public void createContents(File file, BaconNumber bacon, Graph graph){
            try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] split = line.split("\t");
                String actorString = split[0];
                if (!bacon.actors.contains(actorString)){
                     bacon.actors.add(actorString);
                }
                String movieString = split[1];
                if (!bacon.movies.contains(movieString)){
                     bacon.movies.add(movieString);
                }
                if (!bacon.movieMap.containsKey(movieString)) {
                    bacon.movieMap.put(movieString, new ArrayList<>());
                }
                if (!bacon.actorMap.containsKey(actorString)) {
                    bacon.actorMap.put(actorString, new ArrayList<>());
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found");
        }

        for(Map.Entry<String, List<String>> entry : bacon.actorMap.entrySet()){
           Vertex actorVertex = new Vertex(entry.getKey());
           List<String> features = entry.getValue();
           for(String title : features){
                actorVertex.items.add(title);
           }
           graph.addVertex(actorVertex);
        }

        //please note for this part that I did follow the lab instructions I've just created a lot of helper functions to do what youre asking
        //for every movie in the list
        for(String movie : bacon.movies){
            //find the vertices that have these movies in their items and return the list of vertices
            ArrayList<Vertex> vertexList = graph.findItem(movie);
            //for every source vertex in that list of vertices
            for (Vertex source : vertexList){
                //add an edge to its edge list that connects it to every other vertex/destination in the list
                for (Vertex destination : vertexList){
                    if(destination != source){
                        graph.addEdge(source, destination, movie);
                    }
                }
            }
            
        }


    }

    public static void main(String[] args) {
        String filename = args[0];
        File file = new File(filename);
        BaconNumber bacon = new BaconNumber();
        Graph graph = new Graph();
        bacon.createContents(file, bacon, graph);


        
    }
}