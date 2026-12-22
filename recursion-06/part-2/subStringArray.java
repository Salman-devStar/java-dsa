import java.util.ArrayList;

public class subStringArray {
   public ArrayList<Integer> subsetSums(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        int idx = 0, sum = 0;
        sums(idx,sum,arr,list);
        return list;
        
    }
    public void sums(int idx, int sum, int[] arr,ArrayList<Integer> ans){
        if(idx == arr.length){
            ans.add(sum);
            return;
        }
        sums(idx+1,sum+arr[idx],arr,ans);
        sums(idx+1,sum,arr,ans);
    } 
}
