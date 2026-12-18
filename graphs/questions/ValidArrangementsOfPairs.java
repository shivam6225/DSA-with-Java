package questions;

import java.util.*;

public class ValidArrangementsOfPairs {

    class Solution {
        Map<Integer, Deque<Integer>> graph;
        Stack<Integer> stack;
        public int[][] validArrangement(int[][] pairs) {
            Map<Integer,Integer> degree = new HashMap<>();
            graph = new HashMap<>();

            for(int[] pair:pairs){
                degree.put(pair[1],degree.getOrDefault(pair[1],0)+1);
                degree.put(pair[0],degree.getOrDefault(pair[0],0)-1);
                if(!graph.containsKey(pair[0])){
                    graph.put(pair[0],new ArrayDeque<>());
                }
                graph.get(pair[0]).offer(pair[1]);
            }

            int idx = -1;

            for(int[] pair:pairs){
                if(degree.get(pair[0])==-1){
                    idx=pair[0];
                }
            }
            if(idx==-1){
                idx=pairs[0][0];
            }

            int[][] path = new int[pairs.length][2];
            stack = new Stack<>();
            path(idx);

            int i=0;
            while(i<pairs.length){
                path[i][0]=stack.pop();
                path[i][1]=stack.peek();
                i++;
            }

            return path;
        }

        public void path(int U){
            Deque<Integer> queue = graph.get(U);
            while(queue!=null && !queue.isEmpty()){
                int V = queue.poll();
                path(V);
            }
            stack.push(U);
        }

    }
}
