import java.util.Arrays;

public class twoSumSort_7 {
    public static void main(String[] args) {
        int[] numbers= {0,1 ,-2 ,1,0, 5};
        Arrays.sort(numbers);
       int n = numbers.length;
       int target = 6;
        int i=0, j=n-1;
        while(i<j){
            if(numbers[i]+numbers[j] == target){
                // return new int[]{i+1,j+1};
            } 
            else if(numbers[i]+numbers[j] > target){
                j--;
            } 
           else{
            i++;
           }
        }
        // return new int[]{-1,-1};ko


    }
       
    
  
}
