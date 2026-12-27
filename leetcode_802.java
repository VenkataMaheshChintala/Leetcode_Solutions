import java.util.ArrayList;
import java.util.List;

public class leetcode_802 {
    public boolean helper(int[][] graph, boolean[] visited,boolean[] dp, int current) {
        boolean temp;
        if(graph[current].length == 0) return true;
        if(!visited[current]) {
            visited[current] = true;
            for(int i=0;i<graph[current].length;i++) {
                temp = helper(graph,visited,dp,graph[current][i]);
                if(!temp) {
                    return false;
                }
            }
        } else {
            return dp[current];
        }
        return dp[current] = true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans = new ArrayList<>();
        boolean[] visited = new boolean[graph.length];
        boolean[] dp = new boolean[graph.length];
        for(int i=0;i<graph.length;i++) {
            if(helper(graph,visited,dp,i)) {
                ans.add(i);
            }
        }
        return ans;
    }
}
