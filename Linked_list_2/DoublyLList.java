public class DoublyLList{
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val = val;
        }
    }

    public static class DLL{
        Node head;
        Node tail;
        int size;

        void insertAtHead(int val){
            Node temp = new Node(val);
            if(head == null) head = tail = temp;
            else{
                temp.next = head;
                head.prev = temp;
                head = temp;
            }
            size++;
        }
        void insertAtTail(int val){
            Node temp = new Node(val);
            if(head == null) head = tail = temp;
            else{
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
            size++;
        }

        void display(){
            System.out.println("right printing");
            Node temp = head;
            while (temp!=null) {
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }

        void displayReverse(){
            System.out.println("reverse printing");
            Node temp = tail;
            while (temp != null) {
                System.out.print(temp.val+" ");
                temp = temp.prev;
            }
            System.out.println();
        }
        void deleteAtHead(){
            if(size == 0){
                System.out.println("empty list");
            }
            if(size == 1) head = tail = null;
            else{
                head = head.next;
                head.prev = null;
            }
        }

        void deleteAtTail(){
            if(size == 0){
                System.out.println("empty list");
            }
            if(size == 1) head = tail = null;else{
                tail = tail.prev;
                tail.next = null;
            }
        }

        void insert(int idx, int val){
            if(idx<0 || idx>size){
                System.out.print("invalid idx");
                return;
            }
            if(idx == 0){
                insertAtHead(val);
                return;
            }
            if(idx == size){
                insertAtTail(val);
                return;
            }
            Node a = new Node(val);
            Node temp = head;
            for(int i=1; i<=idx-1; i++){
                temp = temp.next;
            }

            Node  b = temp.next;
            temp.next = a;
            a.prev = temp;
            a.next = b;
            b.prev = a;
        }

        void deleteAtIdx(int idx){
         // homework    
        }

    }
    public static void main(String[] args) {
       DLL list = new DLL();
       list.insertAtHead(10);
       list.insertAtHead(20);
       list.insertAtHead(30);
       list.insertAtHead(40);
       list.insertAtHead(50);
       list.display();

       list.insertAtTail(100);
       list.display();
    //    list.displayReverse();

       list.deleteAtHead();
       list.display();

       list.deleteAtTail();
       list.display();
    }
}