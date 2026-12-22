public class mergeTwoSortedArrays{
    public static void main(String[] args) {
       int[] arr1 = {1,3,5,7,9};
       int[] arr2 = {2,4,6,8,10,12,15};
       int n = arr1.length+arr2.length;
       int[] arr3 = new int[n];

       int i=0,j=0,k=0;
       while (i<arr1.length && j<arr2.length) {
            if(arr1[i] < arr2[j]){
                arr3[k]= arr1[i];
                k++;
                i++;
            }
            else{
                arr3[k] = arr2[j];
                j++;
                k++;
            }
       }
      
       while (i<arr1.length) {
            arr3[k] = arr1[i];
            k++;
            i++;
        
       }
       while (j<arr2.length) {
            arr3[k] = arr2[j];
            k++;
            j++;
       }



       for(int ele: arr3){
        System.out.print(ele +" ");
       }
    }
}