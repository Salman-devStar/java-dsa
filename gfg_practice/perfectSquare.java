public class perfectSquare{
    public static void main(String[] args){
        int n = 5;
         int ans = 0;
        for(int i=1; i<n; i++){
            if(n%i ==0){
                ans++;
            }
        }
        System.out.println(ans);
    }
}