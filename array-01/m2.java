public class m2{
    public static void main(String[] args) {
        int nums[] = {3,0,1};
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        
        for (int num : nums) {
            actualSum += num;
        }
        int res = expectedSum - actualSum;
        System.out.println(res);
    }
}