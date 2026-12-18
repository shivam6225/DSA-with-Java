package traversal;

import java.util.ArrayList;
import java.util.PriorityQueue;

//undirected weighted graph
public class BellmanFord {

    static class Edge{
        int source;
        int destination;
        int weight;

        public Edge(int source,int destination,int weight){
            this.source=source;
            this.destination=destination;
            this.weight=weight;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1,2));
        graph[0].add(new Edge(0,2,4));

        graph[1].add(new Edge(1,2,-4));

        graph[2].add(new Edge(2,3,2));

        graph[3].add(new Edge(3,4,4));

        graph[4].add(new Edge(4,1,-10));
    }

    public static void main(String[] args) {
        int V=5;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        bellmanFord(graph,0,V);

    }
    //O(E.V)
    //Doesn't work for negative weight cycle
    //If there is a negative weight in cycle , there is no point in finding shortest path
    public static void bellmanFord(ArrayList<Edge>[] graph , int src , int V){
        int[] dist = new int[V];
        for(int i=0;i<V;i++){
            if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }

        for(int k=0;k<V-1;k++){
            for(int i=0;i<V;i++){
                for(int j=0;j<graph[i].size();j++){
                    Edge neighbour = graph[i].get(j);
                    int u=neighbour.source;
                    int v=neighbour.destination;
                    int w=neighbour.weight;

                    if(dist[u]!=Integer.MAX_VALUE && dist[u]+w<dist[v]){
                        dist[v]=dist[u] + w;
                    }
                }
            }
        }

        for(int dis:dist){
            System.out.print(dis+" ");
        }
        //detect cycle
        for(int i=0;i<V;i++){
            for(int j=0;j<graph[i].size();j++){
                Edge neighbour = graph[i].get(j);
                int u=neighbour.source;
                int v=neighbour.destination;
                int w=neighbour.weight;

                if(dist[u]!=Integer.MAX_VALUE && dist[u]+w<dist[v]){
                    dist[v]=dist[u] + w;
                }
            }
        }
        System.out.println();
        for(int dis:dist){
            System.out.print(dis+" ");
        }
    }




    public static class Pair implements Comparable<Pair>{
        int node;
        int dist;

        public Pair(int n,int d){
            this.node=n;
            this.dist=d;
        }

        @Override
        public int compareTo(Pair p2){
            return this.dist - p2.dist;
        }

    }

    //O(E+ ElogV)
    public static void dijkstra(ArrayList<Edge>[] graph,int src,int V){
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(src,0));

        int[] dis = new int[V];
        boolean[] vis = new boolean[V];
        dis[src]=0;

        for(int i=0;i<V;i++){
            if(i!=src){
                dis[i] = Integer.MAX_VALUE;
            }
        }

        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.node]){
                vis[curr.node]=true;

                for(int i=0;i<graph[curr.node].size();i++){
                    Edge neighbour = graph[curr.node].get(i);

                    int u = neighbour.source;
                    int v = neighbour.destination;
                    int w = neighbour.weight;

                    if(dis[u]+w < dis[v]){
                        dis[v]=dis[u]+w;
                        pq.add(new Pair(v,dis[v]));
                    }

                }
            }
        }

        for (int i = 0; i < V; i++) {
            System.out.print(dis[i]+" ");
        }

    }
}
