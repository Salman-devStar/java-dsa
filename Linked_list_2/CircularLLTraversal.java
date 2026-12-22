public class CircularLLTraversal {
    public static class Node{
        int data;
        Node next;

        Node(int val){
            data = val;
        }
    }

    public static void main(String[] args) {
        
    }

    public static void printLL(Node head) {
        Node temp = head.next;
        System.out.println(temp.data);
        while(temp != head){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }


}
