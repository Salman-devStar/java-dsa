public class forEach2D {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3,4},{5,6,7,8},{9,10,11,12}
        };

        for (int[] a: arr) {
            for (int ele : a) { 
                System.out.print(ele+" ");
            }
            System.out.println();
        }

    }
}
