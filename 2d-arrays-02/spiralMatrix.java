public class spiralMatrix{
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3,4,5,6}, 
            {7,8,9,10,11,12}, 
            {13,14,15,16,17,18},
            {19,20,21,22,23,24},
            {25,26,27,28,29,30}
        };

        int m = arr.length;//rows
        int n = arr[0].length;// columns
        int totalEle = n*m;
        int count = 0;

        // spiral matrix logic start.
        int fir_row = 0,las_row=m-1, fir_col = 0, las_col=n-1;

        while (count<totalEle) {

            // print first row
            for (int i = fir_col; i <= las_col; i++) {
                System.out.print(arr[fir_row][i]+" ");
                count++;
            }
            if(count>=totalEle) break;
            fir_row++;

            // print last column 
            for (int i = fir_row; i <= las_row; i++) {
                System.out.print(arr[i][las_col]+" ");
                count++;
            }
            if(count>=totalEle) break;
            las_col--;

            // print last row 
            for (int i = las_col; i >= fir_col; i--) {
                System.out.print(arr[las_row][i]+" ");
                count++;
            }
            if(count>=totalEle) break;
            las_row--;

            // print first column 
            for (int i =las_row ; i >= fir_row; i--) {
                System.out.print(arr[i][fir_col]+" ");
                count++;
            }
            if(count>=totalEle) break;
            fir_col++;
            
        }
        
    }
}