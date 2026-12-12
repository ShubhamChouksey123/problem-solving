/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {


    public int rob(Map<Pair<TreeNode, Boolean> , Integer> count, TreeNode root, boolean take) {
        
        if(root == null) return 0;
        if(count.containsKey(new Pair<>(root, take)) ) return count.get(new Pair<>(root, take) );
        
        int sumTake = 0;
        if(take){
            sumTake = root.val + rob(count, root.left, false) + rob(count, root.right, false);
        }
        int sumNotTake = rob(count, root.left, true) + rob(count, root.right, true);

        int optimalValue = Math.max(sumTake, sumNotTake);
        count.put(new Pair<>(root, take), optimalValue);
        return optimalValue;
    }
    
    public int rob(TreeNode root) {
        
        Map<Pair<TreeNode, Boolean> , Integer> count = new HashMap<>();
        return rob(count, root, true);
    }
}