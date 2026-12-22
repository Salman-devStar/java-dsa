public class MergeTwoSortedList {
    public static class Node{
        int data;
        Node next;

        Node(int val){
            data = val;
        }
    }

    public static void main(String[] args) {
        // important for interviews as well;
    }
    public static Node MergeTwo(Node h1, Node h2){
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