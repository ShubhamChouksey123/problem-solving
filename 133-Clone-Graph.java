/*
// Definition for a Node.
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
*/

class Solution {
    
    private Node cloneGraphUtil(Map<Node, Node> nodeToCopyNode, Node node) {
        
        if(nodeToCopyNode.containsKey(node)) return nodeToCopyNode.get(node);
        if(node == null) return null;

        Node copyNode = new Node(node.val);
        nodeToCopyNode.put(node, copyNode);
        
        for(int i = 0 ; i < node.neighbors.size() ; i++){
            copyNode.neighbors.add(cloneGraphUtil(nodeToCopyNode, node.neighbors.get(i)));
        }
        return copyNode;
    }
    
    public Node cloneGraph(Node node) {

        Map<Node, Node> nodeToCopyNode = new HashMap<>(); 
        cloneGraphUtil(nodeToCopyNode, node);  
        return nodeToCopyNode.get(node);
    }
}