import java.util.PriorityQueue;

public class Basics_heap{
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(10);
        pq.add(20);
        pq.add(30);
        pq.add(-15);
        pq.add(3);
       pq.add(40);
        System.out.println(pq);
        pq.remove();
        pq.peek();//minimum
        System.out.println(pq.size());

        for(int ele: pq){
            System.out.print(ele+" ");
        }
    }
}