public class missingInLeetcode{
    public static void main(String[] args) {
        int[] arr = {3,0,1};

        int n = arr.length+1;

        int sum = n*(n+1)/2;
        System.out.print("sum is: ");
        System.out.println(sum);
        int arraySum = 0;

        for(int ele: arr){
            arraySum += ele;
        }
        System.out.println(arraySum);

        int res = sum-arraySum;
        System.out.println(res);
    }
}