import java.util.ArrayList;
import java.util.HashSet;

public class elementsInRange {
    public static void main(String[] args) {
        // missingRange()
    }
    public ArrayList<Integer> missingRange(int[] arr, int low, int high){
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int ele: arr) set.add(ele);
        for(int i=low; i<=high; i++){
            if(!set.contains(i)) ans.add(i);
        }

        return  ans;


    }
}
