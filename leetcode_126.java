import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class leetcode_126 {
    public void backtrack(String beginWord,String current,HashMap<String, List<String>> map, List<String> path,List<List<String>> ans) {
        if(current.equals(beginWord)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            ans.add(temp);
            return;
        }
        for(String parent : map.get(current)) {
            path.add(parent);
            backtrack(beginWord,parent,map,path,ans);
            path.remove(path.size()-1);
        }
    }
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> hashSet = new HashSet<>(wordList);
        List<List<String>> list = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        if(!hashSet.contains(endWord)) return list;
        Deque<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        char ch;
        boolean shouldBreak = false;
        while(!queue.isEmpty() && !shouldBreak) {
            int size = queue.size();
            HashSet<String> level = new HashSet<>();
            for(int i=0;i<size;i++) {
                StringBuffer current = new StringBuffer(queue.poll());
                String currentString = current.toString();
                for(int pl=0;pl< current.length();pl++) {
                    char originalChar = current.charAt(pl);
                    for(ch = 'a';ch <= 'z';ch++) {
                        if(ch == originalChar) continue;
                        current.setCharAt(pl,ch);
                        String next = current.toString();
                        if(hashSet.contains(next)) {
                            map.computeIfAbsent(next, k -> new ArrayList<>()).add(currentString);
                            if(level.add(next)) queue.add(next);
                            if(next.equals(endWord)) shouldBreak = true;
                        }
                    }
                    current.setCharAt(pl, originalChar);
                }
            }
            hashSet.removeAll(level);
        }
        if(!shouldBreak) {
            return list;
        }
        List<String> path = new ArrayList<>();
        path.add(endWord);
        backtrack(beginWord,endWord,map,path,list);
        return list;
    }   
}
