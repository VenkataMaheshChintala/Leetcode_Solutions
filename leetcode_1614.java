import java.util.Stack;

public class leetcode_1614 {
    public int maxDepth(String s) {
        int ans = 0;
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i) == '(') {
                stack.push(i);
            } else if (s.charAt(i) == ')') {
                ans = Math.max(ans,stack.size());
                stack.pop();
            } else {
                continue;
            }
        }
        return ans;
    }
}
