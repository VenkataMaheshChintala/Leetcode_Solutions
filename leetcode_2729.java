public class leetcode_2729 {
    public boolean isFascinating(int n) {
        StringBuffer string = new StringBuffer();
        string.append(n);
        string.append(2*n);
        string.append(3*n);
        boolean[] check = new boolean[10];
        for(int i=0;i<string.length();i++) {
            int index = Character.getNumericValue(string.charAt(i));
            if(index == 0) return false;
            if(check[index]) return false;
            else check[index] = true;
        }
        return true;
    }
}
