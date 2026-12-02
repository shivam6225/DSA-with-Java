package questions;

import java.util.*;

public class FindEventualSafeStates {

    class Solution {
        private static boolean[] vis;
        private static boolean[] rec;
        public List<Integer> eventualSafeNodes(int[][] graph) {
            int n=graph.length;

            List<Integer> list = new ArrayList<>();
            vis = new boolean[n];
            rec = new boolean[n];

            for(int i=0;i<n;i++){
                if(!dfs(i,graph)){
                    list.add(i);
                }
            }

            return list;
        }

        public boolean dfs(int curr,int[][] graph){
            rec[curr]=true;
            vis[curr]=true;

            for(int i=0;i<graph[curr].length;i++){
                int neighbour = graph[curr][i];
                if(rec[neighbour]){
                    return true;
                }
                if(!vis[neighbour] && dfs(neighbour,graph)){
                    return true;
                }
            }
            rec[curr]=false;
            return false;
        }
    }
}
