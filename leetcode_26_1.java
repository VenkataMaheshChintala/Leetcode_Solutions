public class leetcode_26_1 {
    public static int removeDuplicates(int[] nums) {
        int ci = 0;
        int ei = 1;
        while(ci < nums.length) {
            while(ei < nums.length && nums[ci] == nums[ei]) {
                ei++;
            }
            if(ei == nums.length) break;
            nums[++ci] = nums[ei];
        }
        return ci+1;
    }
}
