
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res=new ArrayList<>();
        int n=s.length();
        int m=p.length();

        if(m>n) return res;

        HashMap<Character,Integer> h1=new HashMap<>();
        HashMap<Character,Integer> h2=new HashMap<>();

        for(int i=0;i<m;i++){
            char ch1=p.charAt(i);
            h1.put(ch1,h1.getOrDefault(ch1,0)+1);

            char ch2=s.charAt(i);
            h2.put(ch2,h2.getOrDefault(ch2,0)+1);
        }

        if(h1.equals(h2)) res.add(0);

        for(int j=m;j<n;j++){
            char ch=s.charAt(j-m);
            h2.put(ch,h2.get(ch)-1);

            if(h2.get(ch)==0) h2.remove(ch);

            char ch2=s.charAt(j);
            h2.put(ch2,h2.getOrDefault(ch2,0)+1);

            if(h1.equals(h2)) res.add(j-m+1);
        }

        return res;
    }
}
