import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class addingOne{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] arr = {1,2,9};
        int carry = 1;
        int n = arr.length;

        for (int i=n-1; i>=0; i--) {
            if(arr[i]+carry <= 9){
                list.add(arr[i]+carry);
                carry = 0;
            }   
            else{
                list.add(0);
                carry = 1;
            }         
        }
        if(carry == 1){
            list.add(carry);
        }

        Collections.reverse(list);

        System.out.println(list);
    }
}