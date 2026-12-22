public class MiddleOfLL {
    public  static class Node{
        int data;
        Node next;

        Node(int val){
            data = val;
        };
    }
    public static void main(String[] args) {
        
    }
    // gfg middle of a linked List , difficulty easy, 
    // not a one pass solution -method 1;
    public static int getMiddle(Node head){
        int length = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            length++;
        }
        temp = head;
        for(int i=0; i<length/2; i++){
            temp = temp.next;
        }
        return temp.data;
    }
    // slow fast approach
    public static  int getMiddle2(Node head){
        Node slow = head;
        Node fast = head;
        while (fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    // homework delete middle of a linked list; using slow fast approach.

}
