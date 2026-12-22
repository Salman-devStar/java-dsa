import java.util.ArrayList;

public class common{
    public static void main(String[] args){
        int[] a = {1,2,3,5,4,7,9};
        int[] b = {2,9,13,11,1,4};
        int j=0;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<a.length; i++){
            if(a[i] == b[j]){
                list.add(a[i]);
                j++;
            }
        }

        System.err.print(list);
    }
}