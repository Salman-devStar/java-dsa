import java.util.*;

public class PrintSubStrings {
    public static void main(String[] args) {
        String s = "abc";
        List<String> list = new ArrayList<>();
        subSets("",s,0 , list);
        System.out.println(list);
    }
    public static void subSets(String ans,String s, int idx, List<String> list){
        if(idx == s.length()) {
           if(ans.length() != 0) list.add(ans);
            return ;
        }
        char ch = s.charAt(idx);

        subSets(ans+ch, s, idx+1 , list); // pick
        subSets(ans, s, idx+1, list); // skip
    }
}
