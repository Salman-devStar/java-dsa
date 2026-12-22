import java.util.ArrayList;


    public static void main(String[] args) {
        int a[] = {1, 4, 4, 6, 7}, b[] = {1, 2, 3, 6, 7};
        ArrayList<Integer> list = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) {
                // Duplicate check for a[i]
                if (list.isEmpty() || list.get(list.size() - 1) != a[i]) {
                    list.add(a[i]);
                }
                i++; j++;
            } 
            else if (a[i] < b[j]) {
                // Duplicate check for a[i]
                if (list.isEmpty() || list.get(list.size() - 1) != a[i]) {
                    list.add(a[i]);
                }
                i++;
            } 
            else {
                // Duplicate check for b[j]
                if (list.isEmpty() || list.get(list.size() - 1) != b[j]) {
                    list.add(b[j]);
                }
                j++;
            }       
        }
        
        // Agar array 'a' mein elements bach gaye hon
        while (i < a.length) {
            if (list.isEmpty() || list.get(list.size() - 1) != a[i]) {
                list.add(a[i]);
            }
            i++;
        }
        
        // Agar array 'b' mein elements bach gaye hon
        while (j < b.length) {
            if (list.isEmpty() || list.get(list.size() - 1) != b[j]) {
                list.add(b[j]);
            }
            j++;
        }

        System.out.println(list);
    }
