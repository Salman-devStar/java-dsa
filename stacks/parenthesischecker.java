import java.util.*;

public class parenthesischecker{
    public static void main(String[] args) {
        String s = "{{}}";
        isBalanced(s);
    }
    public static boolean isBalanced(String s){
        Stack<Character> st = new Stack<>();
        int n = s.length();
        if(n%2 == 0) return false;
        for(int i=0;i<n; i++){
            char ch = s.charAt(i);

            if(ch == '('||ch =='['||ch=='{') st.push(ch);
            else{
                if(st.size() ==0) return false;
                char top = st.peek();
                if(sameStyle(top,ch));
                else return false;
            }

        }
        return (st.size() == 0);
    }
    public static boolean sameStyle(char a, char b){
        if(a=='(' && b == ')') return true;
        if(a=='[' && b == ']') return true;
        if(a=='{' && b == '}') return true;
       
        return false;
    }
}