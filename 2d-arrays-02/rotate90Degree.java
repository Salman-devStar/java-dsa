public class rotate90Degree {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}
        };
        System.out.println("start matrix: ");
        print(arr);

        // ! transpose
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < i; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        System.out.println("after transpose: ");
        print(arr);
        //!reverse each row
        for (int i = 0; i < arr.length; i++) {
            int startCol = 0, endCol = arr[0].length-1;
            while (startCol<endCol) {
                int temp = arr[i][startCol];
                arr[i][startCol] = arr[i][endCol];
                arr[i][endCol] = temp;
                startCol++;
                endCol--;
            }
        }
        
        System.out.println("after rotate: ");
        print(arr);
    }

    public static void print(int[][] arr){
        for (int[] a : arr) {
            for (int ele : a) {
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
