class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        int ind=0; 
        int ans=Integer.MAX_VALUE;
        long curr=0;
        for(int i=0;i<n;i++){
            total-=nums[i];
             long totAvg=0;
            if(i<(n-1)){
                totAvg =total/(n-i-1);
            }
            curr+=nums[i];
            long currAvg=curr/(i+1);
            if(ans> Math.abs(currAvg-totAvg)){
                ans=Math.abs((int)currAvg-(int)totAvg);
                ind=i;
            }
        }
        return ind;
    }
}