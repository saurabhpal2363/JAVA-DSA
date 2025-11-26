import java.util.*;

public class CycleDetection {
    static class Edge {
        int src; 
        int dest;
        
        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Directed Graph

    // public static void createGraph(ArrayList<Edge> graph[]) {
    //     for(int i=0; i<graph.length; i++) {
    //         graph[i] = new ArrayList<Edge>();
    //     }

    //     graph[0].add(new Edge(0, 2));
    //     graph[1].add(new Edge(1, 0));
    //     graph[2].add(new Edge(2, 3));
    //     graph[3].add(new Edge(3, 0));
    // }

    // public static boolean isCycleDirected(ArrayList<Edge> graph[], boolean vis[], int curr, boolean rec[]) {
    //     vis[curr] = true;
    //     rec[curr] = true;

    //     for(int i=0; i<graph[curr].size(); i++) {
    //         Edge e = graph[curr].get(i);
    //         if(rec[e.dest]) {
    //             return true;
    //         }
    //         else if(!rec[e.dest]) {
    //             if(isCycleDirected(graph, vis, e.dest, rec)) {
    //                 return true;
    //             }
    //         }
    //     }

    //     rec[curr] = false;
    //     return false;
    // }

    // public static void main(String[] args) {
    //     int V = 4;

    //     ArrayList<Edge> graph[] = new ArrayList[V];
    //     createGraph(graph);

    //     boolean vis[] = new boolean[V];
    //     boolean rec[] = new boolean[V];
    //     for(int i=0; i<V; i++) {
    //         if(!vis[i]) {
    //             boolean isCycle = isCycleDirected(graph, vis, 0, rec);
    //             if(isCycle) {
    //             System.out.println(isCycle);
    //             break;
    //             }
    //         }
    //     }
    // }

    // Undirected Graph 

    public static void createGraph(ArrayList<Edge> graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));
        graph[1].add(new Edge(1, 0));
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 0));
        graph[3].add(new Edge(3, 0));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 0));
        graph[5].add(new Edge(5, 0));
    } 

    public static boolean isCycleUndirected(ArrayList<Edge> graph[], boolean vis[], int curr, int par) {
        vis[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(vis[e.dest] && e.dest != par) {
                return true;
            }
            else if(!vis[e.dest]) {
                if(isCycleUndirected(graph, vis, e.dest, par)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int V = 6;

        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        
        System.out.println(isCycleUndirected(graph, new boolean[V], 0, -1));
    }
}