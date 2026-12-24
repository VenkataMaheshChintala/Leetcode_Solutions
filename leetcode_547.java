public class leetcode_547 {
    public void helper(int[][] isConnected, boolean[] visited,int current) {
        if(!visited[current]) {
            visited[current] = true;
            for(int i=0;i<isConnected[current].length;i++) {
                if(!visited[i] && isConnected[current][i] == 1 && i != current) {
                    helper(isConnected,visited,i);
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];
        int count = 0;
        for(int i=0;i<isConnected.length;i++) {
            if (!visited[i]) {
                helper(isConnected, visited, i);
                count++;
            }
        }
        if(count == 0) return isConnected.length;
        return count;
    }
}
