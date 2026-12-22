public class implementViaArray {
    public static class CircularQueue {
      int[] arr;
      int front;
      int rear;
      int size;
      CircularQueue( int capacity){
        arr = new int[capacity];
      }

      void add(int val){
        if(size == arr.length){
          System.out.println("Queue if Full");
          return ;
        }
        arr[rear] = val;
        rear++;
        if(rear == arr.length) rear = 0;
        size++;
      }

      int remove(){
        if(size == 0){
          System.out.println("Queue if empty");
          return -1;
        }
        int ele = arr[front];
        front++;
        if(front == arr.length) front = 0;
        size--;
        return ele;

      }

      int peek(){
        if(size == 0){
          System.out.println("Queue if empty");
          return -1;
        }
        return arr[front];
      }

      void display(){
        if(size == 0) return;
        if(front>=rear){
          for(int i=front; i<arr.length; i++){
            System.out.print(arr[i]+" ");
          }
          for(int i=0; i<rear; i++){
            System.out.print(arr[i]+" ");
          }
        }
        else {
          for(int i=front; i<rear; i++){
            System.out.print(arr[i]+" ");
          }
        }
        System.out.println();
      }
        
    }
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);
        q.add(10);
        q.add(20);
        q.add(30);
        q.display();
        q.remove();
        q.add(40);
        q.display();
        System.out.println(q.peek());
    }

}
