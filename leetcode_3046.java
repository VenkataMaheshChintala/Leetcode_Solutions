import java.util.ArrayList;
import java.util.List;

public class leetcode_3046 {
    public boolean isPossibleToSplit(int[] nums) {
        if(nums.length %2 != 0) return false;
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        for(int i=0;i<nums.length;i++) {
            int num = nums[i];
            if(list1.contains(num)) {
                if(list2.contains(num)) {
                    return false;
                } else {
                    list2.add(num);
                }
            } else {
                list1.add(num);
            }
        }
        return true;
    }
}
