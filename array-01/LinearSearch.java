import java.util.Scanner;

public class LinearSearch{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("enter what you want to search: ");
        int x = sc.nextInt();
        System.out.print("enter array elements: ");
        int[] arr = new int[6];
        for(int i=0;i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        // int flag = false;
        // for(int i=0;i<arr.length; i++){
        //     if(x == arr[i]){
        //        flag = true;
        //        break;
        //     }
        // }

        // if(flag) System.out.print("present");
        // else  System.out.print("Not present");


        //! using one variable
        int found = -1;
        for(int i=0;i<arr.length; i++){
            if(x == arr[i]){
               found = i;
               break;
            }
        }

        if(found != -1) System.out.print("present at index: "+found);
        else  System.out.print("Not present");

        
        sc.close();

    }
}