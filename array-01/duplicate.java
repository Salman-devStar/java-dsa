public class duplicate{

    public static void main(String[] args) {
        int[] arr = {3,4,8,7,9,13,7,1};
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j =i+1; j < n; j++) {
                if(arr[i] == arr[j])
                    System.out.println("duplicate found "+arr[i]);
            }
        }
    }
}