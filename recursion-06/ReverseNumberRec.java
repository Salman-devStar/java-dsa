public class ReverseNumberRec {
    
    // Recursive method with an accumulator parameter
    public static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        return reverse(n / 10, rev * 10 + n % 10);
    }

    public static void main(String[] args) {
        int number = 12345;
        int result = reverse(number, 0);
        System.out.println("Original: " + number);
        System.out.println("Reversed: " + result);
    }
}