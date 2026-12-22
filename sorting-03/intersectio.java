import java.util.ArrayList;
import java.util.Arrays;

public class intersectio {
    public static void main(String[] args) {
        int[] a = { 1, 2 ,1, 3, 1};
        int[] b = {3, 1 ,3, 4, 1};

        ArrayList<Integer> list = new ArrayList<>();

        Arrays.sort(a);
        Arrays.sort(b);
        int i=0,j=0;
        while(i<a.length && j<b.length){
            if(a[i]==b[j]){
                if(list.isEmpty() || list.get(list.size()-1) != a[i]){
                    list.add(a[i]);
                }
                i++; j++;
            }
            else if(a[i]<b[j]){
              i++;
            }else{
                j++;
            }
        }

        System.err.println(list);
    }
}
