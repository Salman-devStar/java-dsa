public class MinInEachRow {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3,4},{5,6,7,8},{9,10,11,12}
        };

        // pehle sare maximum find karo in each row, then os mai se jo minimum ho wo answer.

       int MinOutOfMax = Integer.MIN_VALUE;
        for(int i=0; i<3; i++){
            
            int max = arr[i][0];
            for(int j=0;j<4;j++){
              if(arr[i][j]>max){
                max = arr[i][j];
              }
            }
            if(i==0){// first maximum of is mai daldo , is ke baqi maximum ke sath check karo ke sab se min find karna hia
                MinOutOfMax = max;
            }
            if(max<MinOutOfMax){
                MinOutOfMax = max;
            }
            
            
        }
        System.out.println(MinOutOfMax);
    }
}
