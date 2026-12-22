package gfg;

import java.util.ArrayList;
public class nthFaboStoreinList {


    public ArrayList<Integer> fibonacciNumbers(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        if (n <= 0) {
            return list;
        }
        // Helper function ko call karein jo list ko bhar dega
        fillFibonacci(n, list);
        return list;
    }
    
    private void fillFibonacci(int n, ArrayList<Integer> list) {
        // Base case: jab list ka size 'n' ho jaye toh ruk jayein
        if (list.size() == n) {
            return;
        }
        
        // Pehle do numbers ke liye direct 0 aur 1 add karein
        if (list.size() == 0) {
            list.add(0);
        } else if (list.size() == 1) {
            list.add(1);
        } else {
            // Agla number pichle do numbers ka sum hoga
            int prev1 = list.get(list.size() - 1);
            int prev2 = list.get(list.size() - 2);
            list.add(prev1 + prev2);
        }
        
        // Recursive call agle index ke liye
        fillFibonacci(n, list);
    }

}

