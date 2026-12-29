import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public class leetcode_365 {
    public boolean canMeasureWater(int x, int y, int target) {
        int left_cap = x,right_cap = y,right_current = 0,left_current = 0,new_left,new_right;
        Queue<List<Integer>> queue = new ArrayDeque<>();
        HashSet<List<Integer>> hashSet = new HashSet<>();
        List<Integer> temp = new ArrayList<>();
        List<Integer> temp1;
        temp.add(left_current);
        temp.add(right_current);
        hashSet.add(temp);
        queue.offer(temp);
        while (!queue.isEmpty()) {
            temp1 = new ArrayList<>(queue.poll());
            left_current = temp1.get(0);
            right_current = temp1.get(1);
            if((left_current + right_current == target) || left_current == target || right_current == target) return true;
            temp1.clear();
            // fill left
            temp1.add(left_cap);
            temp1.add(right_current);
            if(!hashSet.contains(temp1)) {
                queue.offer(new ArrayList<>(temp1));
                hashSet.add(new ArrayList<>(temp1));
            }
            temp1.clear();
            // fill right
            new_right = right_cap;
            temp1.add(left_current);
            temp1.add(new_right);
            if(!hashSet.contains(temp1)) {
                queue.offer(new ArrayList<>(temp1));
                hashSet.add(new ArrayList<>(temp1));
            }
            temp1.clear();
            // empty left
            temp1.add(0);
            temp1.add(right_current);
            if(!hashSet.contains(temp1)) {
                queue.offer(new ArrayList<>(temp1));
                hashSet.add(new ArrayList<>(temp1));
            }
            temp1.clear();
            // empty right
            temp1.add(left_current);
            temp1.add(0);
            if(!hashSet.contains(temp1)) {
                queue.offer(new ArrayList<>(temp1));
                hashSet.add(new ArrayList<>(temp1));
            }
            temp1.clear();
            // pour right to left
            if(left_current + right_current > left_cap) {
                new_left = left_cap;
                new_right = right_current - (left_cap - left_current);
            } else {
                new_left = right_current + left_current;
                new_right = 0;
            }
            temp1.add(new_left);
            temp1.add(new_right);
            if(!hashSet.contains(temp1)) {
                queue.offer(new ArrayList<>(temp1));
                hashSet.add(new ArrayList<>(temp1));
            }
            temp1.clear();
            // pour left to right
            if(right_current + left_current > right_cap) {
                new_right = right_cap;
                new_left = left_current - (right_cap - right_current);
            } else {
                new_left = 0;
                new_right = right_current + left_current;
            }
            temp1.add(new_left);
            temp1.add(new_right);
            if(!hashSet.contains(temp1)) {
                queue.offer(new ArrayList<>(temp1));
                hashSet.add(new ArrayList<>(temp1));
            }
            temp1.clear();
        }
        return false;
    }
}
