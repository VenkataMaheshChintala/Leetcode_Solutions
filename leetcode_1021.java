import java.util.Stack;

public class leetcode_1021 {
    public static String removeOuterParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        StringBuilder ans = new StringBuilder(s);
        int i = 0;
        while(i < ans.length()) {
            if(ans.charAt(i) == '(') {
                stack.push(i);
                i++;
            } else {
                if(stack.size() == 1) {
                    ans.deleteCharAt(i);
                    ans.deleteCharAt(stack.pop());
                    i--;
                } else {
                    stack.pop();
                    i++;
                }
            }
        }
        return ans.toString();
    }
}
