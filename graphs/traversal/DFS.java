package traversal;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class DFS {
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
        graph[0].add(new Edge(0,2));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,4));


        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,5));

        graph[3].add(new Edge(4,2));
        graph[3].add(new Edge(4,3));
        graph[3].add(new Edge(4,5));

        graph[3].add(new Edge(5,3));
        graph[3].add(new Edge(5,4));
        graph[3].add(new Edge(5,6));

        graph[3].add(new Edge(6,5));
    }

    public static void main(String[] args) {
        int V=7;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);
        boolean[] visit = new boolean[V];
        for(int i=0;i<V;i++){
            if(!visit[i]){
                dfs(graph,0,visit);
            }
        }

        //dfsIterative(graph,0,visit);
    }

    private static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] visit) {
        System.out.print(curr+" ");
        visit[curr]=true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!visit[e.destination]){
                dfs(graph,e.destination,visit);
            }
        }
    }

    private static void dfsIterative(ArrayList<Edge>[] graph, int start, boolean[] visit) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.pop();

            // Skip if already visited (a node can be pushed multiple times before being popped)
            if (visit[curr]) {
                continue;
            }

            System.out.print(curr + " ");
            visit[curr] = true;

            // Push neighbors onto the stack
            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                if (!visit[e.destination]) {
                    stack.push(e.destination);
                }
            }
        }
    }
}
