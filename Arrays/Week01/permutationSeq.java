
import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {
        
        List<Integer> list = new ArrayList<>();
        
        int fact = 1;
        
        // Store numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            list.add(i);
            fact *= i;
        }
        
        // Convert k to 0-based indexing
        k--;
        
        StringBuilder ans = new StringBuilder();
        
        for (int i = n; i >= 1; i--) {
            
            fact = fact / i;
            
            int index = k / fact;
            
            ans.append(list.get(index));
            
            list.remove(index);
            
            k = k % fact;
        }
        
        return ans.toString();
    }
}
