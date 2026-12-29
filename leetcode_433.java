import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;

public class leetcode_433 {
    public int minMutation(String startGene, String endGene, String[] bank) {
        if(bank.length == 0) return -1;
        HashSet<String> hashSet = new HashSet<>(Arrays.asList(bank));
        if(!hashSet.contains(endGene)) return -1;
        Deque<String> queue = new ArrayDeque<>();
        queue.add(startGene);
        int ans = 0;
        while(!queue.isEmpty()) {
            int size = queue.size();
            for(int i=0;i<size;i++) {
                StringBuffer current = new StringBuffer(queue.poll());
                if(current.toString().equals(endGene)) return ans;
                for(int pl=0;pl< current.length();pl++) {
                    char originalChar = current.charAt(pl);
                    char[] chars = {'A','C','G','T'};
                    for(int j=0;j<chars.length;j++) {
                        if(chars[j] == originalChar) continue;
                        current.setCharAt(pl,chars[j]);
                        String next = current.toString();
                        if(hashSet.contains(next)) {
                            queue.add(next);
                            hashSet.remove(next);
                        }
                    }
                    current.setCharAt(pl, originalChar);
                }
            }
            ans++;
        }
        return -1;
    }
}
