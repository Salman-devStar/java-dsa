public class TwoSum{
    public static void main(String[] args){
        int target = 10;

        int[] arr = {4,5,5,9,12,14};
        int n = arr.length;

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n;j++){
                if(arr[i]+arr[j] == target){
                    System.out.print("we found the target at indices: i: "+i+" j: "+j);
                }
        
            }
        }
    }
}