class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int diff = nums[1] - nums[0];
        int count = 1;
        prefix[0] = 1;
        for(int i=1;i<n;i++){
            if(nums[i]-nums[i-1]==diff){
                count++;
            } else{
                diff=nums[i]-nums[i-1];
                count=2;
            }
            prefix[i]=count;
        }
        diff=nums[n-1]-nums[n-2];
        count=1;
        suffix[n-1]=1;
        for(int i=n-2;i>=0;i--){
            if(nums[i+1]-nums[i]==diff){
                count++;
            } else{
                diff=nums[i+1]-nums[i];
                count=2;
            }
            suffix[i]=count;
        }
        int ans=0;
        ans=Math.max(suffix[1]+1,prefix[n-2]+1);
        for(int i=1;i<n-1;i++){
            int length=Math.max(prefix[i-1],suffix[i+1])+1;
            ans=Math.max(ans,length);
            if((nums[i+1]-nums[i-1])%2==0){
                int d=(nums[i+1]-nums[i-1])/2;
                int left=1;
                if(i>=2 && nums[i-1]-nums[i-2]==d){
                    left=prefix[i-1];
                }
                int right=1;
                if(i<=n-3 && nums[i+2]-nums[i+1]==d){
                    right=suffix[i+1];
                }
                ans=Math.max(ans,left+right+1);
            }
        }
        return ans;
    }
}