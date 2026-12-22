import java.util.HashMap;

public class SubSetArray {
    public static void main(String[] args) {
        
    }
    public boolean isSubset(int[] a, int[] b){

        HashMap<Integer,Integer> aMap = new HashMap<>();
        for(int i: a){
            if(aMap.containsKey(i)){
                int freq = aMap.get(i);
                aMap.put(i, freq+1);
            }
            else aMap.put(i, 1);
        }

        HashMap<Integer,Integer> bMap = new HashMap<>();
        for(int i: b){
            if(!aMap.containsKey(i)) return false;
            if(bMap.containsKey(i)){
                int freq = bMap.get(i);
                bMap.put(i, freq+1);
            }else{
                bMap.put(i, 1);
            }
        }

        for(int ele: bMap.keySet()){
            int freq = bMap.get(ele);
            int aFreq = aMap.get(ele);
            if(aFreq<freq) return false;
        }

        return true;
    }
}
