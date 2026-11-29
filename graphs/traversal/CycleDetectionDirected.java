package traversal;

import java.util.ArrayList;

public class CycleDetectionDirected {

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

        graph[1].add(new Edge(2,1));
        graph[2].add(new Edge(2,3));

        graph[2].add(new Edge(3,4));

        graph[3].add(new Edge(2,4));
    }

    public static void main(String[] args) {
        int V=4;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);
        //boolean[] visit = new boolean[V];
        boolean[] visit = new boolean[V];
        boolean[] rec = new boolean[V];
        boolean isCycle=false;
        for(int i=0;i<V;i++){
            if(!visit[i]){
                isCycle = isCycleDirected(graph,0,visit,rec);
                if(isCycle){
                    break;
                }
            }
        }
        System.out.println(isCycle);
    }

    //Modified DSA
    //O(V+E)
    private static boolean isCycleDirected(ArrayList<Edge>[] graph, int curr, boolean[] visit,boolean[] rec) {
        visit[curr]=true;
        rec[curr]=true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            //cycle
            if(rec[e.destination]){
                return true;
            }
            if(!visit[e.destination] &&  isCycleDirected(graph,e.destination,visit,rec)){
                    return true;
            }
        }
        rec[curr]=false;
        return false;
    }
}
