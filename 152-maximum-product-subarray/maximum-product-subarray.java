class Solution {
    public int maxProduct(int[] nums) {
        int suf=1;
        int pre=1;
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(suf==0)suf=1;
            if(pre==0) pre=1;
            pre*=nums[i];
            suf*=nums[nums.length-1-i];
            ans=Math.max(ans,Math.max(pre,suf));
        }
        return ans;
        
    }
}