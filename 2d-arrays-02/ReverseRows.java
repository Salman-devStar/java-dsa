public class ReverseRows {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}
        };
        System.out.println("start array: ");
        print(arr);
        System.out.println();

        // reverse rows
        for (int i = 0; i < arr.length; i++) {
            int rowFirst = 0, rowLast=arr[0].length-1;
            while (rowFirst<rowLast) {
                int temp = arr[i][rowFirst];
                arr[i][rowFirst] = arr[i][rowLast];
                arr[i][rowLast] = temp;
                rowFirst++;
                rowLast--;
            }
        }

        // just change variables names

        for (int i = 0; i < arr.length; i++) {
            int j = 0, k=arr[0].length-1;
            while (j<k) {
                int temp = arr[i][j];
                arr[i][j] = arr[i][k];
                arr[i][k] = temp;
                j++;
                k--;
            }
        }
        System.out.println("after reverse rows: ");
        print(arr);
        System.out.println();

        // reverse columns
        for (int i = 0; i < arr[0].length; i++) {
            int colFirst = 0, colLast=arr[0].length-1;
            while (colFirst<colLast) {
                int temp = arr[colFirst][i];
                arr[colFirst][i] = arr[colLast][i];
                arr[colLast][i] = temp;
                colFirst++;
                colLast--;
            }
        }
        System.out.println("after reverse columns: ");
        print(arr);
        System.out.println();

    }

    public static void print(int[][] arr){
       for (int[] is : arr) {
        for (int is2 : is) {
            System.out.print(is2+" ");
        }
        System.out.println();
       }
        System.out.println();
    }
}
