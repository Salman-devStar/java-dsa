public class minMaxSumLevels{
    /**
     * Node
     */
    public class Node {
        int data;
        Node left;
        Node right;
        Node(int val){
            this.data = val;
        }
        
    }
    public class Quad{
        int max;
        int min;
        int size;
        int sum;
        Quad(int max, int min, int size, int sum){
            this.max = max;
            this.min = min;
            this.size = size;
            this.sum = sum;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        maxMinSizeSum(a);
    }
    public static Quad maxMinSizeSum(Node root){
        if(root == null) new Quad(Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        Quad lst = maxMinSizeSum(root.left);
        Quad rst = maxMinSizeSum(root.right);
        int max = Math.max(root.data, Math.max(lst.max,rst.max));

        int min = Math.min(root.data, Math.min(lst.min,rst.min));

        int size = 1 + lst.size + rst.size;
        int sum = root.data + lst.sum + rst.sum;

        return new Quad(max, min, size, sum);
    }
}