
public class IntersectionNode {
    public static class ListNode{
        int val;
        ListNode next;
    }
     public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        
        int length1=0;
        int length2=0;
        ListNode temp1 = headA;
        ListNode temp2 = headB;
        while(temp1 != null){
            temp1 = temp1.next;
            length1++;
        }
        while(temp2 != null){
            temp2 = temp2.next;
            length2++;
        }
        ListNode slow = headB;
        ListNode fast = headA;
        return slow;
    }
}
