package questions;

import java.util.*;

public class CourseScheduleII {
    class Solution {
        private  static List<List<Integer>> adj;
        private  static Deque<Integer> stack;
        private  static boolean[] vis;
        private  static boolean[] rec;
        public int[] findOrder(int numCourses, int[][] prerequisites) {
            adj = new ArrayList<>(numCourses);

            for(int i=0;i<numCourses;i++){
                adj.add(new ArrayList<>());
            }

            for(int[] dep:prerequisites){
                adj.get(dep[1]).add(dep[0]);
            }

            stack = new ArrayDeque<>();
            vis= new boolean[numCourses];
            rec= new boolean[numCourses];

            for(int i=0;i<numCourses;i++){
                if(!vis[i]){
                    if(dfs(i)){
                        return new int[]{};
                    }
                }
            }


            int[] arr = new int[numCourses];


            for(int i=0;i<numCourses;i++){
                arr[i]=stack.pop();
            }


            return arr;
        }

        public boolean dfs(int curr){
            rec[curr]=true;
            vis[curr]=true;
            for(int neighbour:adj.get(curr)){
                if(rec[neighbour]){
                    return true;
                }

                if(!vis[neighbour] && dfs(neighbour)){
                    return true;
                }
            }
            rec[curr]=false;
            stack.push(curr);
            return false;
        }
    }

}
