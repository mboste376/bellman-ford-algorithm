public class Bellmanford {
    static int V = 4; // Total number of vertices in the graph

    // This class represents an edge connecting two vertices

    static class Edge {

        int source, destination, weight; // Starting point, ending point and weight


        Edge(int s, int d, int w) { // Constructor to create an edge

            source = s; // Assign starting vertex

            destination = d; // Assign destination vertex

            weight = w; // Assign edge weight

        }

    }

    // Method that performs the Bellman-Ford algorithm

    static void bellmanFord(Edge[] edges, int source) {

        int[] distance = new int[V]; // Array to store shortest distances

        // Initialize all vertices with infinity

        for (int i = 0; i < V; i++) {

            distance[i] = Integer.MAX_VALUE; // Means distance is unknown

        }

        distance[source] = 0; // Distance from source to itself is zero

        // Relax all edges V-1 times

        for (int i = 1; i < V; i++) {

            // Go through every edge in the graph

            for (Edge edge : edges) {
                int u = edge.source; // Get starting vertex

                int v = edge.destination; // Get destination vertex

                int w = edge.weight; // Get edge weight

                // Check whether a shorter path exists

                if (distance[u] != Integer.MAX_VALUE &&

                    distance[u] + w < distance[v]) {
                    distance[v] = distance[u] + w; // Update shortest distance

                }

            }

        }

 

        // Check for reachable negative-weight cycles

        for (Edge edge : edges) {

 

            int u = edge.source; // Starting vertex

            int v = edge.destination; // Destination vertex

            int w = edge.weight; // Edge weight

 

            // If distance can still decrease, a negative cycle exists

            if (distance[u] != Integer.MAX_VALUE &&

                distance[u] + w < distance[v]) {

 

                System.out.println("Negative weight cycle detected!");

                return; // Stop the method

            }

        }

 

        // Display the shortest distances

        System.out.println("Shortest distances from source:");

 

        for (int i = 0; i < V; i++) {

            System.out.println("Vertex " + i + " = " + distance[i]);

        }

    }

 

    // Main method where program execution begins

    public static void main(String[] args) {

 

        // Create graph edges (source, destination, weight)

        Edge[] edges = {

            new Edge(0, 1, 4),  // A to B, weight 4

            new Edge(0, 2, 5),  // A to C, weight 5

            new Edge(1, 3, -2), // B to D, weight -2

            new Edge(2, 3, 3)   // C to D, weight 3

        };

 

        bellmanFord(edges, 0); // Run algorithm starting from vertex A (0)

    }

}