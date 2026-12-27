import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class leetcode_721 {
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
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int[] parents = new int[accounts.size()];
        for(int i=0;i<parents.length;i++) {
            parents[i] = i;
        }
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<accounts.size();i++) {
            for(int j=1;j<accounts.get(i).size();j++) {
                if(!map.containsKey(accounts.get(i).get(j))) {
                    map.put(accounts.get(i).get(j),i);
                } else {
                    union(parents,i,map.get(accounts.get(i).get(j)));
                }
            }
        }
        HashMap<Integer,List<String>> groups = new HashMap<>();
        for (String key : map.keySet()) {
            int parent = parent(parents,map.get(key));
            if(groups.containsKey(parent)) {
                List<String> temp = groups.get(parent);
                temp.add(key);
            } else {
                List<String> temp = new ArrayList<>();
                temp.add(key);
                groups.put(parent,temp);
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for(List<String> temp : groups.values()) {
            List<String> temp1 = new ArrayList<>();
            int parent = parent(parents,map.get(temp.getFirst()));
            temp1.add(accounts.get(parent).getFirst());
            Collections.sort(temp);
            temp1.addAll(temp);
            ans.add(temp1);
        }
        return ans;
    }
}
