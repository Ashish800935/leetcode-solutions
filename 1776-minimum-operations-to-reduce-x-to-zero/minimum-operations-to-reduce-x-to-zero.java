class Solution {
    public int minOperations(int[] nums, int x) {
        int sum = 0;
        for (int val : nums) {
            sum += val;
        }

        int left = 0;
        int sum2 = 0;
        int maxLen = -1;
        int target=sum-x;
        if(target<0) return -1;
        if (target == 0) return nums.length;

        for (int right = 0; right < nums.length; right++) {
            sum2 += nums[right];

            while (sum2 > target && left <= right) {
                sum2 -= nums[left];
                left++;
            }

            if (sum2 == target) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }
        return maxLen==-1?-1:nums.length-maxLen;

    }

}