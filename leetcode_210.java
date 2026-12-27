import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public class leetcode_210 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] ans = new int[numCourses];
        int index = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        int remain = numCourses;
        List<HashSet<Integer>> prereq = new ArrayList<>(numCourses);
        for(int i=0;i<numCourses;i++) {
            prereq.add(i,new HashSet<>());
        }
        for(int i=0;i<prerequisites.length;i++) {
            prereq.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }
        for(int i=0;i<prereq.size();i++) {
            if(prereq.get(i).isEmpty()) {
                queue.offer(i);
                ans[index] = i;
                index++;
                remain--;
            }
        }
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for(int i=0;i<prereq.size();i++) {
                if(prereq.get(i).contains(current)) {
                    prereq.get(i).remove(current);
                    if(prereq.get(i).isEmpty()) {
                        queue.offer(i);
                        ans[index] = i;
                        index++;
                        remain--;
                    }
                }
            }
        }
        if(remain != 0) return new int[0];
        return ans;
    }
}
