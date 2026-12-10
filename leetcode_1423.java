public class leetcode_1423 {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0,minSum = Integer.MAX_VALUE,index = -1,window_size = cardPoints.length - k;
        for(int i=0;i<window_size;i++) {
            sum += cardPoints[i];
        }
        index = 0;
        minSum = sum;
        for(int i=1;i<=cardPoints.length-window_size;i++) {
            sum -= cardPoints[i-1];
            sum += cardPoints[i+window_size-1];
            if(sum < minSum) {
                minSum = sum;
                index = i;
            }
        }
        int ans = 0;
        for(int i=0;i<index;i++) {
            ans += cardPoints[i];
        }
        for(int i=index+window_size;i<cardPoints.length;i++) {
            ans += cardPoints[i];
        }
        return ans;
    }
}
