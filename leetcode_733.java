import java.util.ArrayDeque;
import java.util.Queue;

public class leetcode_733 {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int spc = image[sr][sc];
        if (spc == color) return image;
        Queue<Integer> queue = new ArrayDeque<>();
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        image[sr][sc] = color;
        queue.offer(sr);
        queue.offer(sc);
        while (!queue.isEmpty()) {
            int row = queue.poll();
            int col = queue.poll();
            for (int i = 0; i < 4; i++) {
                int nr = row + dr[i];
                int nc = col + dc[i];
                if (nr >= 0 && nr < image.length && nc >= 0 && nc < image[0].length && image[nr][nc] == spc) {
                    image[nr][nc] = color;
                    queue.offer(nr);
                    queue.offer(nc);
                }
            }
        }
        return image;
    }
}
