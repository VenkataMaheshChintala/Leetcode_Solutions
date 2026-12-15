import java.util.ArrayDeque;
import java.util.Queue;

public class leetcode_994 {
    public int orangesRotting(int[][] grid) {
        int rotten = 0,fresh = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        Queue<Integer> queue = new ArrayDeque<>();
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        for(int i=0;i<grid.length;i++) {
            for(int j=0;j<grid[i].length;j++) {
                if(grid[i][j] == 1) fresh++;
                if(grid[i][j] == 2) {
                    rotten++;
                    queue.offer(i);
                    queue.offer(j);
                }
            }
        }
        int length = queue.size();
        int ans = 0;
        while (!queue.isEmpty()) {
            length = queue.size();
            if(fresh == 0) break;
            for(int j=0;j<length/2;j++) {
                int row = queue.poll();
                int col = queue.poll();
                visited[row][col] = true;
                for (int i = 0; i < 4; i++) {
                    int nr = row + dr[i];
                    int nc = col + dc[i];
                    if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length) {
                        if(grid[nr][nc] == 1) {
                            grid[nr][nc] = 2;
                            fresh--;
                            if (!visited[nr][nc]) {
                                queue.offer(nr);
                                queue.offer(nc);
                            }
                        }
                    }
                }
            }
            ans++;
        }
        if(fresh > 0) return -1;
        return ans;
    }
}
