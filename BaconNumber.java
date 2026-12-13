
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class BaconNumber {
    public Set<String> actors;
    public Set<String> movies;
    //map of every actor with a list of their movies
    public Map<String, List<String>> actorMap;
    public Map<String, List<String>> movieMap;
    public Graph graph;
    public List<String> path;

    public BaconNumber() {
        this.actors = new HashSet<>();
        this.movies = new HashSet<>();
        this.actorMap = new HashMap<>();
        this.movieMap = new HashMap<>();
        this.path = new ArrayList<>();
    }

    public void createContents(File file, BaconNumber bacon){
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

                if (!bacon.actorMap.containsKey(actorString)) {
                    bacon.actorMap.put(actorString, new ArrayList<>());
                }
                bacon.actorMap.get(actorString).add(movieString);

                if (!bacon.movieMap.containsKey(movieString)) {
                    bacon.movieMap.put(movieString, new ArrayList<>());
                }
                bacon.movieMap.get(movieString).add(actorString);
               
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

    public List<String> pathBuild(HashMap<Vertex, Edge> rawPath, Vertex goal, Vertex center){
        Edge edge = rawPath.get(goal);
        //base case if there was only one link
        if (edge.source.equals(center)){
            this.path.add(center.name);
            this.path.add(" --> ");
            this.path.add(edge.destination.name);
        }
        else{
        //until we get to the node which has the center as its predecessor 
        while(!edge.source.equals(center)){      
            Vertex current = edge.destination;
            String curName = current.name;
            String labelName = edge.label;
            this.path.add(curName);
            this.path.add(" --> ");
            this.path.add(labelName);
            this.path.add(" --> ");
            Vertex predecessor = edge.source;
            edge = rawPath.get(predecessor);
        }
        this.path.add(edge.destination.name);
        this.path.add(" --> ");
        this.path.add(edge.label);
        this.path.add(" --> ");
        this.path.add(edge.source.name);

    }
        return this.path;
    }

    public List<String> findPath(Vertex center, Vertex goal){    
         Queue<Vertex> frontier = new ArrayDeque<>();
         Set<Vertex> explored = new HashSet<>();
         HashMap<Vertex, Edge> rawPath = new HashMap<>();
         frontier.add(center);
         while(!frontier.isEmpty()){
            Vertex current = frontier.poll();
            explored.add(current);
            //find vertex edges/neighbor list
            ArrayList<Edge> edgeList = graph.returnEdges(current);
            for(Edge neighbor : edgeList){
                if(neighbor.destination == goal){
                    //add <Vertex, Edge> item to hashmap 
                    rawPath.put(neighbor.destination, neighbor);
                    this.path = pathBuild(rawPath, goal, center);
                    return this.path;
                }
                else if(!frontier.contains(neighbor.destination) && !explored.contains(neighbor.destination)){
                    rawPath.put(neighbor.destination, neighbor);
                    frontier.add(neighbor.destination);
                }
            }
         }
         //no goal found
         return this.path;
    }

    public void printPath(){
        if(this.path.isEmpty()){
            System.out.println("No Path Found");
        }
        else{
            for(String string : this.path){
            System.out.print(string);
        }
    }
    }




    public static void main(String[] args) {
        BaconNumber bacon = new BaconNumber();
        bacon.graph = new Graph();
        String filename = args[0];
        File file = new File(filename);
       
        String goalString = args[1];
        String centerString = "Kevin Bacon";
        if(args.length == 3){
            centerString = args[2];
        }

        //reading file and creating graph 
        bacon.createContents(file, bacon);

        if(bacon.graph.findVertex(goalString) == null){
            System.out.println("Goal Actor Not Found in File");
            return;
        }

        if(bacon.graph.findVertex(centerString) == null){
            System.out.println("Center Actor Not Found in File");
        }

        else{

        Vertex goal = bacon.graph.findVertex(goalString);
        Vertex center = bacon.graph.findVertex(centerString);
        bacon.findPath(center, goal);
        bacon.printPath();
        }

    }
}