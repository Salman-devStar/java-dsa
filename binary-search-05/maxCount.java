public class maxCount{
    public static void main(String[] args){
        int[] arr = {-5,-4,-3,-2,-1,0,0,0,1,2,3,4,5,10,13,27,80};
        int n = arr.length;
        int lo = 0;
        int hi = n-1;
        int negNum = 0,posNum=0;
        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(arr[mid]>=0) hi = mid-1;
            else lo = mid+1;

            negNum = hi+1;
        }

        lo = 0; hi=n-1;
        while (lo<=hi) {
            int mid = lo+(hi-lo)/2;
            if(arr[mid]<=0) lo = mid+1;
            else hi = mid-1;

            posNum = n-lo;
        }
        int result = Math.max(negNum, posNum);
        System.out.println("the res is: "+result);
        System.out.println(posNum);
        System.out.println(negNum);

        
    }
}