public class KthFromEnd {
    public static class Node{
        int data;
        Node next;

        Node(int val){
            data = val;
        }
    }
    public static void main(String[] args) {
        
    }

    public static int getKthFromLast(Node head, int k){
        Node slow = head;
        Node fast = head;
        for(int i=1; i<=k; i++){
            if(fast == null) return -1;
            fast = fast.next;
        }

        while (fast!=null) {
            fast = fast.next;
            slow = slow.next;
        }

        return slow.data;
    }
}
