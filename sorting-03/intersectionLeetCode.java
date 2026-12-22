import java.util.Arrays;

public class intersectionLeetCode {
    public static void main(String[] args) {
       int[] nums1 =  {1,2,2,1};
       int[] nums2 = {2,2};

        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int[] res = new int[Math.min(nums1.length, nums2.length)];
        int i=0,j=0;
        int idx = 0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]==nums2[j]){
                if(idx == 0 || res[idx-1] != nums1[i]){
                    res[idx] = nums1[i];
                    idx++;
                }
                i++;
                j++;

            }
            else if(nums1[i]<nums2[j]){
                i++;
            }else{
                j++;
            }
        }
        
        for (int k : res) {
            System.out.println(k+" ");
        }
        
    }
}
