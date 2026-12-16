class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 0, n = nums.length;
        int prefix[] = new int[n];
        int suffix[] = new int[n];
        prefix[0] = 1;
        for(int i=1; i<n; i++) {
            if(nums[i] >= nums[i-1]) prefix[i] = prefix[i-1]+1;
            else prefix[i] = 1;
        }
        suffix[n-1] = 1;
        for(int i=n-2; i>=0; i--) {
            if(nums[i] <= nums[i+1]) suffix[i] = suffix[i+1]+1;
            else suffix[i] = 1;
        }
        for(int i=0; i<n; i++) {
            ans = Math.max(ans, Math.max(prefix[i], suffix[i]));
        }
        for(int i=0; i<n-1; i++) {
            ans = Math.max(ans, prefix[i]+1);
        }
        for(int i=n-1; i>0; i--) {
            ans = Math.max(ans, suffix[i]+1);
        }
        for(int i=1; i<n-1; i++) {
            if(nums[i+1] >= nums[i-1]) {
                ans = Math.max(ans, prefix[i-1]+suffix[i+1]+1);
            }
        }
        return ans;
    }
}