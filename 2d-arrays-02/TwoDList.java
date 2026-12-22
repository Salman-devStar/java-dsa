import java.util.ArrayList;

public class TwoDList {

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(5);
        list2.add(5);
        list2.add(6);
        list2.add(7);
        list2.add(8);

        arr.add(list1);
        arr.add(list2);
        // for loop print;
        System.out.println("for loop print");
        for(int i=0;i<arr.size();i++){
            for (int j = 0; j < arr.get(i).size(); j++) {
                System.out.print(arr.get(i).get(j)+" ");   
            }
        }
        System.out.println();
        System.out.println("foreach loop print");

        for (ArrayList<Integer> lst : arr) {
            for (int ele : lst) { 
                System.out.print(ele+",");
            }
        }
    }
}
