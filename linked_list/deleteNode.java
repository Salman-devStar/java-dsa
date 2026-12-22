public class deleteNode {
    public static  class Node {
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(1) ; // 1 6 3 9
        Node b = new Node(6) ; // 1 6 3 9
        Node c = new Node(3) ; // 1 6 3 9
        Node d = new Node(9) ; // 1 6 3 9
        // 1 -> 3 -> 9 expected output x = 2;
        a.next = b;
        b.next = c;
        c.next = d;

        deleteNode(a,2);
        Node temp = a;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }

    }
    public static Node deleteNode(Node head, int x) {
        // code here
        Node temp = head;
        for(int i=1;i<x-1; i++){
            temp = temp.next;
        }
        
        temp.next = temp.next.next;
        return head;
    }
}
