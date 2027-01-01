public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i=1,j=n,ans=n;
        while(i<=j) {
            int mid=i+(j-i)/2;
            if(isBadVersion(mid)) {
                ans=mid;
                j=mid-1;
            }
            else {
                i=mid+1;
            }
        } 
        return ans;
    }
}