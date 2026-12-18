package questions;

import java.util.*;

public class CheapestFlightWithinKStops {

    class Solution {
        public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
            Map<Integer,List<int[]>> graph = new HashMap<>();

            for(int[] i:flights){
                graph.computeIfAbsent(i[0],value-> new ArrayList<>()).add(new int[]{i[1],i[2]});
            }

            int[] steps = new int[n];

            for(int i=0;i<n;i++){
                steps[i]=Integer.MAX_VALUE;
            }

            PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));

            pq.add(new int[]{src,0,0});

            while(!pq.isEmpty()){
                int[] node = pq.poll();
                if(dst==node[0]){
                    return node[1];
                }
                if(node[2]>=k+1 || node[2]>steps[node[0]]){
                    continue;
                }
                steps[node[0]]=node[2];

                for(int[] neighbour:graph.getOrDefault(node[0],Collections.emptyList())){
                    pq.add(new int[]{neighbour[0],neighbour[1]+node[1],node[2]+1});
                }
            }

            return -1;

        }
    }


    class Solution2 {
        public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
            int[] dist = new int[n];

            Arrays.fill(dist,Integer.MAX_VALUE);
            dist[src]=0;

            for(int j=0;j<=k;j++){
                int[] temp = Arrays.copyOf(dist,n);
                for(int[] i:flights){
                    if(dist[i[0]]!=Integer.MAX_VALUE && dist[i[0]]+i[2]<temp[i[1]]){
                        temp[i[1]]=dist[i[0]]+i[2];
                    }
                }
                dist=temp;
            }

            return dist[dst]==Integer.MAX_VALUE?-1:dist[dst];

        }
    }
}
