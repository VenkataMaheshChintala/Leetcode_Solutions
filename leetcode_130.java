import java.util.ArrayList;
import java.util.List;

public class leetcode_130 {
    public List<Integer> regions;
    public void findRegions(char[][] board, int row, int col, boolean[][] visited) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) return;
        if(!visited[row][col]) {
            if (board[row][col] == 'O') {
                visited[row][col] = true;
                regions.add(row);
                regions.add(col);
                findRegions(board, row + 1, col,visited);
                findRegions(board, row, col + 1,visited);
                findRegions(board, row, col - 1,visited);
                findRegions(board, row - 1, col,visited);
            }
        }
    }
    public void solve(char[][] board) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        boolean temp = false;
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board[i].length;j++) {
                visited[i][j] = true;
                if(board[i][j] == 'O') {
                    temp = false;
                    regions = new ArrayList<>();
                    visited = new boolean[board.length][board[0].length];
                    findRegions(board,i,j,visited);
                    for(int k=0;k<regions.size()-1;k+=2) {
                        int row = regions.get(k);
                        int col = regions.get(k+1);
                        if (row <= 0 || row >= board.length-1 || col <= 0 || col >= board[0].length-1) {
                            temp = true;
                            break;
                        }
                    }
                    if(!temp) {
                        for(int k=0;k< regions.size()-1;k+=2) {
                            int row = regions.get(k);
                            int col = regions.get(k+1);
                            board[row][col] = 'X';
                        }
                    }
                }
            }
        }
    }
}
