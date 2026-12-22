public class removeSorted {
    
    public static void main(String[] args) {
        int[] arr = new int[5];
        removeDuplicate(arr);
    }
    public static int removeDuplicate(int[] nums){
        int res = 1;
        for(int i=1; i<nums.length; i++){
            if(nums[i] != nums[i-1]){
                nums[res] = nums[i];
                res++;
            }
        }

        return res;
    }
}
