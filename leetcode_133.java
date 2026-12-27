import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class leetcode_133 {
    class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
    public Node helper(Node node,HashMap<Node,Node> map) {
        Node newNode = new Node(node.val);
        List<Node> newNodeneighbours = new ArrayList<>();
        map.put(node,newNode);
        Node newTemp;
        for(int i=0;i<node.neighbors.size();i++) {
            Node temp = node.neighbors.get(i);
            if(!map.containsKey(temp)) {
                newTemp = helper(temp,map);
                newNodeneighbours.add(newTemp);
                map.put(temp,newTemp);
            } else {
                newNodeneighbours.add(map.get(temp));
            }
        }
        newNode.neighbors = newNodeneighbours;
        return newNode;
    }
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        HashMap<Node,Node> map = new HashMap<>();
        return helper(node,map);
    }
}
