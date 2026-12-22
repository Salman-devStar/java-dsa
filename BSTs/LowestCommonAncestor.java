public class LowestCommonAncestor{
    class Node{
        int data;
        Node left;
        Node right;

    }
    Node LCA(Node root, Node p, Node q){
       if(root.data > p && root.data > q) LCA(root.left,p,q);
       else if(root.data < p && root.data < q) LCA(root.right, p, q);
       else return root;
    } 
}