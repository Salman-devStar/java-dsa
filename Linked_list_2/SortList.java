public class SortList {
    public static class Node{
        int data;
        Node next;

        Node(int val){
            data = val;
        }
    }

    public static void main(String[] args) {
        
    }

    public static Node mergeSort(Node head){
        if(head.next == null) return head;
        Node slow = head;
        Node fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node head2 = slow.next;
        slow.next = null;
        head = mergeSort(head);
        head2 = mergeSort(head2);
        return Merge(head, head2);
    }

    // merge 2 lists ka code
    public static Node Merge(Node h1, Node h2){
        Node i = h1;
        Node j = h2;
        Node dummy = new Node(-1);
        Node k = dummy;

        while(i!=null && j!=null){
            if(i.data <= j.data){
                k.next = i;
                i=i.next;
            }else{
                k.next = j;
                j=j.next;
            }
            k = k.next;
        }
        if(i == null) k.next = j;
        else k.next = i;
        return dummy.next;
    }

}
