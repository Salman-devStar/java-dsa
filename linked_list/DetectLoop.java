public class DetectLoop{
    public static class Node{
        int val;
        Node next;
    }
    public static void main(String[] args) {
        
    }
    public boolean detectLoop(Node head) {
        // code here
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) return true;
        }
        return false;
        
    }
}