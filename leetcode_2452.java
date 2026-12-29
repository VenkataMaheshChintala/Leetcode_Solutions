import java.util.ArrayList;
import java.util.List;

public class leetcode_2452 {
    public boolean compare(String word1,String word2) {
        int count = 0;
        for(int i=0;i<word1.length();i++) {
            if(word1.charAt(i) != word2.charAt(i)) count++;
            if(count > 2) return false;
        }
        if(count > 2) return false;
        else return true;
    }
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> ans = new ArrayList<>();
        for(int i=0;i<queries.length;i++) {
            for(int j=0;j<dictionary.length;j++) {
                if(compare(queries[i],dictionary[j])) {
                    ans.add(queries[i]);
                    break;
                }
            }
        }
        return ans;
    }
}
