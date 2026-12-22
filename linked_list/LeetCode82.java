public class LeetCode82{
    public static class ListNode{
        int val;
        ListNode next;

        ListNode(int val){
            this.val = val;
        }
    }
    public static void main(String[] args){

    }
    public static ListNode removeDuplicates(ListNode head){
        ListNode dummy = new ListNode(-1);
        ListNode t = dummy;
        ListNode i = head;
        while(i!=null){
            if(i.next==null || i.val != i.next.val){ // i will travel
                t.next =  i;
                t = i;
                i = i.next;
            }
            else{ // i.val == i.next.val
                ListNode j = i.next;
                while(j!=null && j.val == i.val){
                    j = j.next;
                }
                i=j;
            }
        }

        t.next = i;
        return dummy.next;

    }

}