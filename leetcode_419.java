public class leetcode_419 {
    public void explore(char[][] grid,int row,int col,boolean[][] visited) {
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) return;
        if(!visited[row][col]) {
            visited[row][col] = true;
            if (grid[row][col] == 'X') {
                explore(grid, row + 1, col, visited);
                explore(grid, row, col + 1, visited);
                explore(grid, row, col - 1, visited);
                explore(grid, row - 1, col, visited);
            }
        }
    }
    public int countBattleships(char[][] grid) {
        int ans = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++) {
            for(int j=0;j<grid[i].length;j++) {
                if(!visited[i][j]) {
                    if(grid[i][j] == 'X') {
                        ans++;
                        explore(grid,i,j,visited);
                    }
                }
                visited[i][j] = true;
            }
        }
        return ans;
    }
}
