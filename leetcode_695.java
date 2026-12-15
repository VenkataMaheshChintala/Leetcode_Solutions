public class leetcode_695 {
    public int area = 0;
    public void explore(int[][] grid,int row,int col,boolean[][] visited) {
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) return;
        if(!visited[row][col]) {
            visited[row][col] = true;
            if (grid[row][col] == 1) {
                area++;
                explore(grid, row + 1, col, visited);
                explore(grid, row, col + 1, visited);
                explore(grid, row, col - 1, visited);
                explore(grid, row - 1, col, visited);
            }
        }
    }

    public int maxAreaOfIsland(int[][] grid) {
        int ans = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++) {
            for(int j=0;j<grid[i].length;j++) {
                if(!visited[i][j]) {
                    if(grid[i][j] == 1) {
                        area = 0;
                        explore(grid,i,j,visited);
                        ans = Math.max(ans,area);
                    }
                }
                visited[i][j] = true;
            }
        }
        return ans;
    }
}
