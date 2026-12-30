import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class leetcode_1331 {
    public int[] arrayRankTransform(int[] arr) {
       HashSet<Integer> set = Arrays.stream(arr)
                             .boxed()
                             .collect(Collectors.toCollection(HashSet::new));
        List<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        int[] ans = new int[arr.length];
        for(int i=0;i<arr.length;i++) {
            int index = Collections.binarySearch(list, arr[i]);
            ans[i] = index+1;
        }
        return ans;
    }
}
