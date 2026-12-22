import java.util.Stack;

public class QueueUsingStack {
    public static  class MyQueue {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> helper = new Stack<>();
        MyQueue(){

        }
        void push(int x){
            while (st.size()>0) {
                helper.push(st.pop());
            }
            st.push(x);
            while (helper.size()>0) {
                st.push(helper.pop());
            }
        }
        int pop(){
            return st.pop();
        }
        int peek(){
            return st.peek();
        }
        boolean empty(){
            return (st.size() ==0 );
        }

    }
    public static void main(String[] args) {
        
    }
}
