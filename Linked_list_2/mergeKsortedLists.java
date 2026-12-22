import  java.util.*;;
public class mergeKsortedLists {

    public static class Node{
        int data;
        Node next;

        Node(int val){
            data = val;
        }
    }

    Node mergeKLists(Node[] arr) {
        ArrayList<Node> ans = new ArrayList<>();
        for(Node n: arr) ans.add(n);
        
        while(ans.size()>1){
            Node a = ans.get(ans.size()-1);
            ans.remove(ans.size()-1);
            
            Node b  = ans.get(ans.size()-1);
            ans.remove(ans.size()-1);
            
            Node c = merge(a,b);
            ans.add(c);
        }
        
        return ans.get(0);
    }
    
    Node merge(Node head1,Node head2){
        Node i = head1;
        Node j = head2;
        Node dummy = new Node(-1);
        Node k = dummy;
        
        while(i!=null && j!=null){
            if(i.data<=j.data){
                k.next =i;
                i=i.next;
            }else{
                k.next = j;
                j = j.next;
            }
            k = k.next;
        }
        if(i==null) k.next = j;
        else k.next = i;
        return dummy.next;
    }
}