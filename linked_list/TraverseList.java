public class TraverseList {
    public static class Node{
        int val;
        Node next;
         
        Node(int val){
            this.val = val;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(50);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        
        // print(a);
        // displayRec(a);
        int res = get(a,3);
        System.out.println(res);


    }
    public static int get(Node head, int idx){
        Node temp = head;
        for(int i=0; i<idx; i++){
            temp = temp.next;
        }
        return temp.val;
    }
    
    public static void print(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void displayRec(Node head){
        Node temp = head;
        if(temp == null) return;
        System.out.println(temp.val);
        displayRec(temp.next);
    }

    
}
