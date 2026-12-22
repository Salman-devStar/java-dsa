public class passByref{

    public static void main(String[] args){
        // ! array is pass by reference
        int[] arr = {1,2,3,4};
         System.out.println("address inside main function: "+arr);
        change(arr);
        System.out.println(arr[3]);

    }


    public static void change(int[] brr){
        System.out.println("address inside function: "+brr);
        
        brr[3] = 400;
    }

    
}