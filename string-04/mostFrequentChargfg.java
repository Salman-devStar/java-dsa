import java.util.Arrays;

public class mostFrequentChargfg {
    public static void main(String[] args) {
        String s1 = "aabbcczzzzzz";

        // method 1 nested loop;
        // !--------------------------------!/
        // int n= s1.length();
        // int maxFreq = -1;
        // char ans = s1.charAt(0);

        // for (int i = 0; i < n; i++) {
        //     int count = 1;
        //     char ch = s1.charAt(i);
        //     for (int j = i+1; j < n; j++) {
        //         if(s1.charAt(j) == ch) count++;
        //     }

        //     if(count>maxFreq){
        //         maxFreq = count;
        //         ans = ch;
        //     } else if(count == maxFreq && ch<ans){
        //         ans = ch;
        //     }
        // }

        // System.out.println(ans);

        // !--------------------------------!/



        // !--------------------------------!/
        // method 2 sorting sliding window algo;
        // !--------------------------------!/

        int n= s1.length();
        int maxFreq = -1;
        char ans = s1.charAt(0);

        char[] arr1 = s1.toCharArray();
        Arrays.sort(arr1);

        int i=0,j=0;
        while(j<n){
            if(arr1[i] == arr1[j]) j++;
            else {
                int freq = j-i;
                if(freq>maxFreq){
                    maxFreq = freq;
                    ans = arr1[i];
                }
                i=j;
            }
        }

        int freq = j-i;
        if(freq>maxFreq){
            maxFreq = freq;
            ans = arr1[i];
        }
        System.out.println(freq);
        System.out.println(ans);


        // method 3 frequency Array 

    }
}
