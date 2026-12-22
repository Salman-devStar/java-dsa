public class RemoveDuplicatesLL {
    public  static  class Node {
        int val;
        Node next;

        Node(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(1);
        Node c = new Node(1);

        Node d = new Node(2);
        Node e = new Node(2);
        Node f = new Node(3);

        Node g = new Node(4);
        Node h = new Node(4);
        Node i = new Node(4);

        a.next = b;
        b.next = c;
        c.next = e;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        h.next = i;
        print(a);
        removeDuplicate(a);
        print(a);

    }
// part 1;
    public static Node removeDuplicate(Node head){
        Node i = head;
        Node j = head;
        while(j!=null){
            if(i.val == j.val) j = j.next;
            else{
                i.next = j;
                i = j;
            }
        }
        i.next = j;

        return  head;
    }
    public static void print(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    
}
