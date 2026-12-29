import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class leetcode_2032 {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        Set<Integer> set1 = Arrays.stream(nums1).boxed().collect(Collectors.toSet());
        Set<Integer> set2 = Arrays.stream(nums2).boxed().collect(Collectors.toSet());
        Set<Integer> set3 = Arrays.stream(nums3).boxed().collect(Collectors.toSet());
        List<Integer> cs = new ArrayList<>(nums1.length + nums2.length + nums3.length);
        for (int n : nums1) cs.add(n);
        for (int n : nums2) cs.add(n);
        for (int n : nums3) cs.add(n);
        int count = 0;
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<cs.size();i++) {
            count = 0;
            if(set1.contains(cs.get(i))) count++;
            if(set2.contains(cs.get(i))) count++;
            if(set3.contains(cs.get(i))) count++;
            if(count >= 2 && !ans.contains(cs.get(i))) ans.add(cs.get(i));
        }
        return ans;
    }
}
