public class maxSumRow{
    public static void main(String[] args) {
         int[][] arr = {
            {1,2,3,4},{5,6,7,8},{9,10,11,12}
        };

        int idx =-1;
        int maxSum = 0;
        for(int i=0; i<3; i++){
            
            int sum = 0;
            for(int j=0;j<4;j++){
              sum += arr[i][j];
            }
            if(sum>maxSum){
                maxSum = sum;
                idx = i; 
                sum = 0;  
            }
            
        }

        
        System.out.println(maxSum);
        System.out.println(idx);
    }
}