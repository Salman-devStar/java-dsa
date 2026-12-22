public class missingInArray {
    public static void main(String[] args) {
        int[] arr = {1};
        int n = arr.length+1;

        int sum = n*(n+1)/2;

        System.out.println(sum);
        int arraySum = 0;
        
        for (int i = 0; i < n-1; i++) {
            arraySum+= arr[i];
        }

    
        System.out.println(arraySum);
        int result = sum-arraySum;
        System.out.println("missing ele is : "+result);
    }
}
