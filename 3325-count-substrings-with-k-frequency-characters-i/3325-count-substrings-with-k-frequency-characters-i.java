import java.util.*;
class Solution {
    public int numberOfSubstrings(String s, int k) {
        int ans = 0, l = 0, valid = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
            if (hm.get(ch) == k)
                valid++;
            while (valid > 0) {
                ans += s.length() - r;
                char ch1 = s.charAt(l);
                if (hm.get(ch1) == k)
                    valid--;
                hm.put(ch1, hm.get(ch1) - 1);
                if (hm.get(ch1) == 0)
                    hm.remove(ch1);
                l++;
            }
        }
        return ans;
    }
}