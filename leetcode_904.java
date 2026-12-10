import java.util.HashMap;

public class leetcode_904 {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int start = 0,end=0,ans = Integer.MIN_VALUE;
        while(end < fruits.length && start <= end) {
            if(map.containsKey(fruits[end])) {
                int temp = map.get(fruits[end]);
                temp++;
                map.put(fruits[end],temp);
            } else {
                if(map.size() < 2) {
                    map.put(fruits[end],1);
                } else {
                    map.put(fruits[end],1);
                    while(map.size() > 2) {
                        int temp = map.get(fruits[start]);
                        temp--;
                        if(temp == 0) map.remove(fruits[start]);
                        else map.put(fruits[start],temp);
                        start++;
                    }
                }
            }
            ans = Math.max(ans,(end-start)+1);
            end++;
        }
        return ans;
    }
}
