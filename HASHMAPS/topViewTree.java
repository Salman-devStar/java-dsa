import java.util.*;

class Node{
    int data;
    Node left;
    Node right;
}
k

public class topViewTree {
    public static void main(String[] args) {
        
    }

    static ArrayList<Integer> topView(Node root){
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> map  = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();
        int minDist = Integer.MAX_VALUE, maxDist = Integer.MIN_VALUE;
        while (q.size()>0) {
            Pair front = q.remove();
            Node node = front.node;
            int dist = front.dist;

            minDist = Math.min(minDist,dist);
            maxDist = Math.max(maxDist,dist);

            if(!map.containsKey(dist)) map.put(dist,node.data);
            if(node.left != null) q.add(new Pair(node.left, dist-1));
            if(node.right != null) q.add(new Pair(node.right, dist+1));
        }

        for(int i=minDist; i<=maxDist; i++){
            ans.add(map.get(i));
        }
        return ans;
    }
}
