import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;

public class leetcode_127 {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> hashSet = new HashSet<>(wordList);
        if(!hashSet.contains(endWord)) return 0;
        Deque<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        char ch;
        int ans = 1;
        while(!queue.isEmpty()) {
            int size = queue.size();
            for(int i=0;i<size;i++) {
                StringBuffer current = new StringBuffer(queue.poll());
                if(current.toString().equals(endWord)) return ans;
                for(int pl=0;pl< current.length();pl++) {
                    char originalChar = current.charAt(pl);
                    for(ch = 'a';ch <= 'z';ch++) {
                        if(ch == originalChar) continue;
                        current.setCharAt(pl,ch);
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
        return 0;
    }
}
