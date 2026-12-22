import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue {
    class MyStack {
        Queue<Integer> q = new LinkedList<>();

        MyStack(){

        }
        void push(int x){
            int n = q.size();
            for(int i=1; i<=n-1;i++){
                q.add(q.remove());
            }
            q.add(x);
        }
        int pop(){
            return q.remove();
        }
        int top(){
            int n = q.size();
            for(int i=1; i<=n-1; i++){
                q.add(q.remove());
            }
            int e = q.remove();
            q.add(e);
            return e;

        }
        boolean empty(){
            return (q.size() == 0);
        }
    }
    public static void main(String[] args) {
        
    }
}
