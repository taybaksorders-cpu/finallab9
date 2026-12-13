import java.util.ArrayList;

public class GraphTest {
    public static void main(String[] args) {
        testAddVertices();
        testAddEdge();
    }

    private static void testAddVertices() {
        Graph graph = new Graph(new ArrayList<>());
        Vertex first = new Vertex("first");
        Vertex second = new Vertex("second");

        graph.addVertex(first);
        graph.addVertex(second);

        assertEquals(2, graph.graph.size(), "vertex count");
        assertSame(first, graph.graph.get(0).getKey(), "first vertex");
        assertSame(second, graph.graph.get(1).getKey(), "second vertex");
        assertTrue(graph.graph.get(0).getValue().isEmpty(), "first adjacency list");
        assertTrue(graph.graph.get(1).getValue().isEmpty(), "second adjacency list");
        assertEquals(Integer.valueOf(0), graph.findVertexInd(first), "first vertex index");
        assertEquals(Integer.valueOf(1), graph.findVertexInd(second), "second vertex index");
    }

    private static void testAddEdge() {
        Graph graph = new Graph(new ArrayList<>());
        Vertex source = new Vertex("source");
        Vertex destination = new Vertex("destination");
        Vertex unrelated = new Vertex("unrelated");
        graph.addVertex(source);
        graph.addVertex(destination);
        graph.addVertex(unrelated);

        graph.addEdge(source, destination, "connects");

        ArrayList<Edge> sourceEdges = graph.graph.get(0).getValue();
        ArrayList<Edge> destinationEdges = graph.graph.get(1).getValue();
        ArrayList<Edge> unrelatedEdges = graph.graph.get(2).getValue();
        assertEquals(1, sourceEdges.size(), "source edge count");
        assertEquals(1, destinationEdges.size(), "destination edge count");
        assertTrue(sourceEdges.get(0) == destinationEdges.get(0), "shared edge representation");
        assertSame(source, sourceEdges.get(0).source, "edge source");
        assertSame(destination, sourceEdges.get(0).destination, "edge destination");
        assertEquals("connects", sourceEdges.get(0).label, "edge label");
        assertTrue(unrelatedEdges.isEmpty(), "unrelated adjacency list");
        assertTrue(graph.findIfEdge(source, destination), "edge lookup");
        assertEquals("connects", graph.findEdgeLabel(source, destination), "edge label lookup");
    }

    private static void assertEquals(Object expected, Object actual, String description) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(description + ": expected <" + expected + "> but was <" + actual + ">");
        }
    }

    private static void assertSame(Object expected, Object actual, String description) {
        if (expected != actual) {
            throw new AssertionError(description + ": expected the same object");
        }
    }

    private static void assertTrue(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description + ": expected true");
        }
    }
}
