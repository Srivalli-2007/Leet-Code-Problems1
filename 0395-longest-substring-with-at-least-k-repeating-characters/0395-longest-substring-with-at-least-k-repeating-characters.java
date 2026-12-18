
import java.util.*;

class Solution {
    public int longestSubstring(String s, int k) 
    {
        return solve(s,k,0,s.length()-1);
    }
    static int solve(String s,int k,int l,int r) {
        if(r-l+1<k)
            return 0;

        HashMap<Character,Integer> hm=new HashMap<>();

        for(int i=l;i<=r;i++) {
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }

        for(int i=l;i<=r;i++) {

            char ch=s.charAt(i);

            if(hm.get(ch)<k) {

                int j=i;

                while(j<=r && hm.get(s.charAt(j))<k)
                    j++;

                return Math.max(
                    solve(s,k,l,i-1),
                    solve(s,k,j,r)
                );
            }
        }

        return r-l+1;
    }
}
