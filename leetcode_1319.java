import java.util.HashSet;
import java.util.Set;

public class leetcode_1319 {
    public int parent(int[] parents,int node) {
        while(parents[node] != node) {
            node = parents[node];
        }
        return node;
    }
    public boolean union(int[] parents, int node1, int node2) {
        int pnode1 = parent(parents, node1);
        int pnode2 = parent(parents, node2);
        if (pnode1 == pnode2) {
            return false;
        }
        parents[pnode2] = pnode1;
        return true;
    }
    public int makeConnected(int n, int[][] connections) {
        int[] parents = new int[n];
        int redundant = 0;
        for(int i=0;i<parents.length;i++) {
            parents[i] = i;
        }
        boolean temp = false;
        for(int i=0;i<connections.length;i++) {
            temp = union(parents,connections[i][0],connections[i][1]);
            if(!temp) redundant++;
        }
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<parents.length;i++) {
            set.add(parent(parents,parents[i]));
        }
        int cc = set.size();
        if(redundant >= cc - 1) {
            return cc - 1;
        } else return -1;
    }
}
