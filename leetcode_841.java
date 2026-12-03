import java.util.ArrayList;
import java.util.List;

public class leetcode_841 {
    public List<Integer> visited;
    public void helper(List<List<Integer>> rooms,int currentRoom,List<Integer> keys) {
        if(visited.contains(Integer.valueOf(currentRoom))) return;
        visited.add(currentRoom);
        for(int i=0;i<rooms.get(currentRoom).size();i++) {
            if(!keys.contains(Integer.valueOf(rooms.get(currentRoom).get(i)))) {
                keys.add(rooms.get(currentRoom).get(i));
                helper(rooms,rooms.get(currentRoom).get(i),keys);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        List<Integer> keys = new ArrayList<>();
        keys.add(0);
        visited = new ArrayList<>();
        helper(rooms,0,keys);
        if(visited.size() == rooms.size()) return true;
        else return false;
    }
}
