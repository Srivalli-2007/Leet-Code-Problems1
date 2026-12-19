class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int ans=-1;
        int l=0,r=0;
        HashMap<Integer, Integer> h1 = new HashMap<>();
        while(r < n) {
            h1.put(fruits[r], h1.getOrDefault(fruits[r], 0) + 1);
            while (h1.size() > 2) {
                h1.put(fruits[l], h1.get(fruits[l]) - 1);
                if (h1.get(fruits[l]) == 0)
                    h1.remove(fruits[l]);
                l++;
            }
            if(h1.size()<=2)
                ans=Math.max(ans,r-l+1);
            r++;
        }
        return ans;
    }
}