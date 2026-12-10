public class leetcode_2091 {
    public int minimumDeletions(int[] nums) {
        int minIndex = 0;
        int maxIndex = 0;
        for(int i=1;i<nums.length;i++) {
            if(nums[i] < nums[minIndex]) minIndex = i;
            if(nums[i] > nums[maxIndex]) maxIndex = i;
        }
        int a = Math.max(maxIndex,minIndex)+1;
        int b = nums.length - Math.min(maxIndex,minIndex);
        int c = Math.min(maxIndex,minIndex)+1 + (nums.length - Math.max(maxIndex,minIndex));
        return Math.min(a,Math.min(b,c));
    }
}
