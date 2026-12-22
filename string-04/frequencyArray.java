public class frequencyArray {
    public static void main(String[] args) {

        // most frequent character ko find;
        


        String s1 = "aabbcczzzzzz";
        int n = s1.length();
        int[] freq = new int[26];
        for(int i=0; i<n; i++){
            char ch = s1.charAt(i);
            int idx = ch-97;
            freq[idx]++;
        }

        int maxFreq = 0;
        char ans = s1.charAt(0);
        for(int i=0; i<26; i++){
            if(freq[i]>maxFreq){
                maxFreq = freq[i];
                ans = (char)(i+97);
            }
        }

        System.out.println(ans);

        


    }
}
