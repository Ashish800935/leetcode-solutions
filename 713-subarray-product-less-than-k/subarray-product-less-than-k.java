class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k==0) return 0;
        int ans=0;
        int l=0;
        int r=0;
        long prod=1;
        while(r<nums.length){
            prod*=nums[r];
            while(prod>=k){
                if(l<r){
                 prod/=nums[l];
                 l++;
                }
                else{
                    break;
                }
                
            }
            if(prod<k)
            ans+=(r-l+1);
            r++;
        }
        return ans;
        
    }
}