public class count{
    public static void main(String[] args) {
        int n = 15234;
        // int count = 0;
        int sum = 0;
        while (n>0) {
            sum+= n%10;
            n = n/10;
        }
        System.out.println(sum);
    }
}