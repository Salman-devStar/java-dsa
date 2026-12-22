public class DeleteNodeFromLL {

    // leetcode 237 delete node in linked list
    public static class ListNode{
        int val;
        ListNode next;

        ListNode(int x){
            val = x;
        }
    }
    public static void main(String[] args) {
        
    }

    // submit it on leetcode 
    public static void DeleteNode(ListNode target){
        target.val = target.next.val;
        target.next = target.next.next;
    }
}
