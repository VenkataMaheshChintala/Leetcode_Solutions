public class leetcode_977 {
    public int[] sortedSquares(int[] nums) {
        int[] ans = new int[nums.length];
        int ind = ans.length-1;
        int left = 0,right = ind;
        while (ind >= 0) {
            int ls = nums[left] * nums[left];
            int rs = nums[right] * nums[right];
            if(ls > rs) {
                ans[ind] = ls;
                left++;
            } else {
                ans[ind] = rs;
                right--;
            }
            ind--;
        }
        return ans;
    }
}
