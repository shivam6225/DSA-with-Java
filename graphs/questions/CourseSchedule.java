package questions;

import java.util.*;

public class CourseSchedule {

    class Solution {
        private static boolean[] vis;
        private static boolean[] rec;
        private static List<Integer>[] adj;
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            adj = new ArrayList[numCourses];

            for(int i=0;i<numCourses;i++){
                adj[i] = new ArrayList<>();
            }

            for(int[] dep:prerequisites){
                adj[dep[0]].add(dep[1]);
            }

            vis= new boolean[numCourses];
            rec= new boolean[numCourses];

            for(int i=0;i<numCourses;i++){
                if(!vis[i]){
                    if(dfs(i)){
                        return false;
                    }
                }
            }

            return true;
        }

        public boolean dfs(int curr){
            rec[curr]=true;
            vis[curr]=true;

            for(int i=0;i<adj[curr].size();i++){
                int neighbour = adj[curr].get(i);

                if(rec[neighbour]){
                    return true;
                }

                if(!vis[neighbour] && dfs(neighbour)){
                    return true;
                }
            }

            rec[curr]=false;
            return false;
        }
    }
}
