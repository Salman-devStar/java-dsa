import java.util.Arrays;
import java.util.Scanner;

public class forEach {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,7,7};
        int[] deepcopy = Arrays.copyOf(arr, arr.length);
        for (int i : arr) {
            System.out.println(i);
        }
        for (int i : deepcopy) {
            System.out.println(i);
        }

        sc.close();
    }
}