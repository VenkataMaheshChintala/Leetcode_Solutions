import java.util.Arrays;

public class leetcode_684 {
    public int[] findRedundantConnection(int[][] edges) {
        int[] cc = new int[edges.length+1];
        Arrays.fill(cc,-1);
        cc[edges[0][0]] = edges[0][0];
        cc[edges[0][1]] = edges[0][0];
        int[] ans = new int[2];
        for(int i=1;i<edges.length;i++) {
            if(cc[edges[i][0]] == cc[edges[i][1]]) {
                if(cc[edges[i][0]] != -1) {
                    ans[0] = edges[i][0];
                    ans[1] = edges[i][1];
                } else {
                    cc[edges[i][0]] = edges[i][0];
                    cc[edges[i][1]] = edges[i][0];
                }
            } else {
                if(cc[edges[i][0]] != -1 && cc[edges[i][1]] != -1) {
                    int oldComponent = cc[edges[i][1]];
                    int newComponent = cc[edges[i][0]];
                    for (int j = 0; j < cc.length; j++) {
                        if (cc[j] == oldComponent) {
                            cc[j] = newComponent;
                        }
                    }
                } else  {
                    if(cc[edges[i][1]] == -1) {
                        cc[edges[i][1]] = cc[edges[i][0]];
                    } else {
                        cc[edges[i][0]] = cc[edges[i][1]];
                    }
                }
            }
        }
        return ans;
    }
}
