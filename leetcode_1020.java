public class leetcode_1020 {
    public int area = 0;
    public boolean explore(int[][] grid,int row,int col,boolean[][] visited) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
            return true;
        }
        if (grid[row][col] == 0 || visited[row][col]) {
            return false;
        }
        visited[row][col] = true;
        area++;
        boolean boundary = (row == 0 || col == 0 || row == grid.length - 1 || col == grid[0].length - 1);
        boolean down = explore(grid, row + 1, col, visited);
        boolean right = explore(grid, row, col + 1, visited);
        boolean left = explore(grid, row, col - 1, visited);
        boolean up = explore(grid, row - 1, col, visited);
        return boundary || down || right || left || up;
    }
    public int numEnclaves(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    area = 0;
                    boolean touchesBoundary = explore(grid, i, j, visited);
                    if (!touchesBoundary) {
                        ans += area;
                    }
                }
            }
        }
        return ans;
    }
}
