public class basicCollection {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class myQueue{
        Node head;
        Node tial;
        int size;

        void  add(int val){
            Node temp = new Node(val);
            if(size == 0) head = tial = temp;
            else{
                tial.next = temp;
                tial = temp;
            }
            size++;
        }

        int remove(){
            if(size == 0){
                System.out.println("Queue is empty");
                return -1;
            }
            int front = head.val;
            head = head.next;
            return front;

        }
        int peek(){
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }else{
                return head.val;
            }
        }
        void display(){
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();

        }
    }
    public static void main(String[] args) {
        myQueue q = new myQueue();
        q.add(10);
        q.add(20);
        q.add(30);
        q.display();
        q.remove();
        q.display();

    }
}