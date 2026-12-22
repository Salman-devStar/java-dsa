public class zerosAndOnes {
    public static void main(String[] args) {
        int[] arr = {0,1,1,1,0,0,0};
        int numberOfZeros = 0;
        int numberOfOnes = 0;

        for (int ele : arr) {
            if(ele == 0) numberOfZeros++;
            else numberOfOnes++;
        }
        
        for (int i = 0; i < arr.length; i++) {
            if(i<numberOfZeros){
                arr[i] = 0;
            }else{
                arr[i] = 1;
            }
        }

        System.out.println("no of zeros: "+numberOfZeros);
        System.out.println("no of one: "+numberOfOnes);
         for (int ele : arr) {
           System.out.print(ele+" ");
        }
    }
}
