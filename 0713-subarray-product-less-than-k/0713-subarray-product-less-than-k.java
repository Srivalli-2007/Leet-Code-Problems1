class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n=nums.length;
        int l=0,r=0;
        long prod=1;
        int count=0;
        if(k<=1){
            return 0;
        }
        while(r<n){
            prod*=nums[r];
             while(prod >= k) {
                prod /= nums[l];
                l++;
            }
            count += r - l + 1;
            r++;
        }
        return count;
    }
}