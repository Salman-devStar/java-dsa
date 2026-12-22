
public class sMax{
    public static void main(String[] args){
        int[] arr = {1,2,5,9,10,12,30,22,7,17};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MAX_VALUE;

        int n = arr.length;
        for(int i=0; i<n; i++){
            if(arr[i]>max){
                max = arr[i];
                System.out.println(smax);
            }
        }
    }
}