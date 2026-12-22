import java.util.*;

public class basic{
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(15);
        // int ans = 0;
        for(int i=0; i<list.size(); i++){
            // if(arr.get(arr[i]) < x){
            //     ans++;
            // }
            System.out.println(list.get(i));
        }
        
        // return ans;
    }
}