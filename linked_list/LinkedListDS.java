public class LinkedListDS {
    public static class Node{
        int val;
        Node next;

        Node(int val){
            this.val = val;
        }
    }

    public static class Linkedlist{
        Node head;
        Node tail;
        int size;


        void addAtTail(int x){
            Node temp = new Node(x);
            if(tail == null){
                head = tail = temp;
                size++;
            }else{
                tail.next = temp;
                tail = temp;
                size++;
            }
        }

        void addAtHead(int x){
            Node temp = new Node(x);
            if(head == null){
                head = tail = temp;
                size++;
            } else{
                temp.next = head;
                head = temp;
                size++;
            }
        }
        void display(){
            if(head == null){
                return;
            }
            System.out.println("the size is: "+size);
            
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
        void deleteAtHead(){
            if(head == null) {
                System.out.println("list is empty");
                return;
            }
            head = head.next;
            if(head==null) tail = null;
            size--;
        }

        int getatIdx(int idx){
            Node temp = head;
            for(int i=0;i<idx; i++){
                temp = temp.next;
            }
            return  temp.val;
        }
  
        void insertIdx(int val,int idx){
            if(idx < 0 || idx>size) {
                System.out.println("Invalid insertion");      
            }
            else if(idx == 0) addAtHead(val);
            else if(idx == size) addAtTail(val);
            else{
                Node temp = head;
                for(int i=0;i<idx; i++){
                    temp = temp.next;
                }
                Node t = new Node(val);
                t.next = temp.next;
                temp.next = t;
                size++;
            }
        }

        void deleteAtIdx(int idx){
            if(idx<0 || idx>=size){
                System.out.println("invalid idx");
            }
            if(idx == 0) deleteAtHead();
            
            Node temp = head;
            for(int i=1; i<=idx-1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            if(idx == size-1) tail=temp;
            size--;
        }

        int search(int tar){

            if(head == null) return -1;
            int idx = 0;

            Node temp = head;
            while(temp != null){
                if(temp.val == tar) return idx;
                temp = temp.next;
                idx++;
            }
            return -1;
        }

    }
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(40);

        ll.addAtHead(50);
        ll.addAtHead(60);
        // ll.display();
        ll.deleteAtHead();
        ll.display();

        ll.insertIdx(100, 2);


        // System.out.println(ll.search(50));
        // System.out.println(ll.search(45));
        ll.display();
        System.out.println(ll.getatIdx(2));
        ll.insertIdx(255, 5);
        ll.display();
        System.out.println(ll.getatIdx(3));
    }
}
