import java.util.*;

public class duplicateGFG {
    public static void main(String[] args) {
        int[] arr = {2,3,1,2,3};
        ArrayList<Integer> ans = FindDuplicates(arr);
        System.out.println(ans);
    }

    public static  ArrayList<Integer> FindDuplicates(int[] arr){
        ArrayList<Integer>  list = new ArrayList<>();

        int n = arr.length;
        int i = 0;
        while(i<n){
            int rightIdx = arr[i]-1;
            if(arr[i] == i+1 || arr[rightIdx] == arr[i]) i++;
            else{
                int temp = arr[i];
                arr[i] = arr[rightIdx];
                arr[rightIdx] = temp;
            }
        }
        for(i=0; i<n; i++){
            if(arr[i] != i+1) list.add(arr[i]);
        }

        return list;
    }
}
