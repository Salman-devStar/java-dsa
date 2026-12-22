public class RotateListLeetcode {
    public  static  class ListNode {
        int val;
        ListNode next;

        ListNode(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        ListNode a = new ListNode(10);
        rotateRight(10,3 );
    }

    private  static ListNode rotateRight(ListNode head, int k){
        if(head == null || head.next == null) return head;
        int n = length(head);
        k = k%n;
        if(k==0) return head;
        ListNode slow = head;
        ListNode fast = head;
        for(int i=1; i<=k+1; i++){
            fast = fast.next;
        }

        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        ListNode a = slow.next;
        slow.next = null;
        ListNode tail = a;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = head;
        return a;
    }

    public static int length(ListNode head){
        ListNode temp = head;
        int len = 0;
        while (temp != null) {
            temp = temp.next;
            len++;
        }
        return len;
    }
}
