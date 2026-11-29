package traversal;

import java.util.ArrayList;

public class CycleDetectionUnDirected {

    static class Edge{
        int source;
        int destination;

        public Edge(int source,int destination){
            this.source=source;
            this.destination=destination;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,4));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));
        //graph[1].add(new Edge(1,4));

        graph[2].add(new Edge(2,1));
        graph[2].add(new Edge(2,3));


        graph[3].add(new Edge(3,2));


        graph[4].add(new Edge(4,0));
        //graph[4].add(new Edge(4,1));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,4));
    }

    public static void main(String[] args) {
        int V=6;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);
        //boolean[] visit = new boolean[V];

        System.out.println(isCycleDetected(graph,0,new boolean[V],-1));
    }

    private static boolean isCycleDetected(ArrayList<Edge>[] graph, int curr, boolean[] visit,int parent) {
        visit[curr]=true;
        for(int i=0;i<graph[curr].size();i++) {
            Edge e = graph[curr].get(i);
            if (visit[e.destination] && parent!= e.destination) {
                return true;
            }
            else if(!visit[e.destination]){
                if (isCycleDetected(graph, e.destination, visit, curr)) {
                    return true;
                }
            }
        }
        return false;
    }
}
