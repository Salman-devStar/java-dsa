import java.util.*;
public class pushElementRecursively {
  

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        st.push(80);
        st.push(30);
        st.push(-2);
        st.push(40);
        st.push(-10);

        // System.out.println(st);
        // pushRec(st, 100);
        // pushRec(st, 120);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
        

    }
    public static void reverse(Stack<Integer> st) {
        if(st.size()==1) return;
        int top = st.pop();
        reverse(st);
        pushAtBottom(st, top);
    }

    public static void  pushAtBottom(Stack<Integer> st,int n){
        if(st.size()==0) {
            st.push(n);
            return;
        }
        int ele = st.pop();
        pushAtBottom(st, n);
        st.push(ele);
    }
} 

