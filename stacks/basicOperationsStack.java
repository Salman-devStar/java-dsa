import java.util.*;
public class basicOperationsStack{
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        st.push(80);
        st.push(30);
        st.push(-2);
        st.push(40);
        st.push(-10);

        int idx = 2;
        while (st.size()>idx+1) {
            st2.push(st.pop());
        }
        System.out.println(st.peek());
        while (st2.size()>0) {
            st.push(st2.pop());
        }

        System.out.println(st);

        // System.out.println(st.peek());//30
        // System.out.println(st);

        // int removeItem = st.pop();
        // System.out.println(removeItem);

        // System.out.println(st.isEmpty());
        // System.out.println(st.size());


        // while(st.size()>0){
        //     System.out.print(st.pop()+" ");
        // }

        // System.out.println("\n"+st.size());

        

    }
}