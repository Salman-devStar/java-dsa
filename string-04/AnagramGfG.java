import java.util.Arrays;

public class AnagramGfG {
    public static void main(String[] args) {
        String s1 = "talent";
        String s2 = "latent";

        //sorting
        // method 1

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();


        Arrays.sort(arr1);
        Arrays.sort(arr2);
        boolean flag = true;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] !=arr2[i] ) {
              flag = false;   
            }
        }

        if(flag == true) System.out.println("yes");
        else System.out.println("no ");
        
    }
}
