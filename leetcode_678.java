public class leetcode_678 {
    Boolean[][] dp;
    public boolean helper(String s, int index, int balance) {
        if (balance < 0) return false;
        if (balance > s.length() - index) return false;
        if (index == s.length()) {
            return balance == 0;
        }
        if (dp[index][balance] != null) {
            return dp[index][balance];
        }
        char ch = s.charAt(index);
        boolean ans = false;
        if (ch == '(') {
            ans = helper(s, index + 1, balance + 1);
        }
        else if (ch == ')') {
            ans = helper(s, index + 1, balance - 1);
        }
        else {
            boolean a = helper(s, index + 1, balance + 1);
            boolean b = helper(s, index + 1, balance - 1);
            boolean c = helper(s, index + 1, balance);
            ans = a || b || c;
        }
        return dp[index][balance] = ans;
    }
    public boolean checkValidString(String s) {
        dp = new Boolean[s.length() + 1][s.length() + 1];
        return helper(s, 0, 0);
    }
}
