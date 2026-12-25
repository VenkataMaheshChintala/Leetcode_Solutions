import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public class leetcode_1971 {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        Queue<Integer> queue = new ArrayDeque<>();
        List<List<Integer>> neighbours = new ArrayList<>(n);
        for(int i=0;i<n;i++) {
            neighbours.add(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++) {
            neighbours.get(edges[i][0]).add(edges[i][1]);
            neighbours.get(edges[i][1]).add(edges[i][0]);
        }
        HashSet<Integer> visited = new HashSet<>();
        queue.offer(source);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            if(node == destination) return true;
            List<Integer> temp = neighbours.get(node);
            for (Integer integer : temp) {
                if (!visited.contains(integer)) {
                    queue.offer(integer);
                    visited.add(integer);
                }
            }
        }
        return false;
    }
}
