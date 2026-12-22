public class basics{
    public static class Node {
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val = val;
        }
    }
    public static void main(String[] args){

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
        System.out.print("product all nodes : ");
        int res = levels(a);
        System.out.println(res);

    }

    public static void display(Node root){
        if(root == null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
    public static int product(Node root){
        if(root == null) return 1;
        return root.val * product(root.left) * product(root.right);
    }
    // not complete
    // public static int productNonZero(Node root){
    //     if(root == null) return 1;
    //     if(root.val>0){
    //        return root.val * product(root.left) * product(root.right);
    //     }else{
    //         return 1;
    //     }
    // }

    public static int levels(Node root){
        if(root == null) return 0;
        return 1+Math.max(levels(root.left), levels(root.right));
    }
}