import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// import javax.swing.tree.TreeNode;

// very very important question 

public class BfsLeetcode {
    
//   Definition for a binary tree node.
  public class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
     TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        
        if(root == null) return ans;
        q.add(root);
        while(q.size()>0){
            List<Integer> a = new ArrayList<>();
            int n = q.size();
            for(int i=0; i<n; i++){
                TreeNode front = q.remove();
                a.add(front.val);
                if(front.left != null){
                    q.add(front.left);
                }
                if(front.right != null){
                    q.add(front.right);
                }
            }
            ans.add(a);
        }
       

        return ans;
    }
}
}
