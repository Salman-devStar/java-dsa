public class searchInSortedMatrix {
    public static void main(String[] args) {
         int[][] arr = {
            {1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}
        };
        int target = 15;
        int i=0, j=arr[0].length-1;
        while (i<arr.length && j>0) {
            if(arr[i][j] > target) j--;
            else if(arr[i][j] < target) i++;
            else{
                
                System.out.println("target is found");
                break;
            } 
        }
    }
}
