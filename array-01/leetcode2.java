public class leetcode2{
    public static void main(String[] args) {
       int[]  nums = {0,1,0,3,12};
       int n = nums.length;
       int i=0;
       int j=n-1;

       while (i<j) {
          if(nums[i] == 0 && nums[j] != 0){
             int temp = nums[i];
             nums[i] = nums[j];
             nums[j] = temp;
          }
          else if(nums[i] != 0){
            i++;
          }
          else if(nums[j] == 0){
            j--;
          }
       }

       for(int ele: nums){
        System.out.println(ele+" ");
       }
       

    }
}