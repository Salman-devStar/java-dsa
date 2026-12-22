public class twoPointer {
    public static void main(String[] args) {
        int[] arr = {1,3,4,8,5,15,10};

        System.out.print("before reverse array: ");
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
        int n = arr.length;
        int i = 0;
        int j = n-1;
        while (i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        } 
        System.out.print("after reverse array: ");
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }
}
