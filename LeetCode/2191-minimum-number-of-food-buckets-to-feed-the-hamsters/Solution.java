class Solution {
    public int minimumBuckets(String hamsters) {
        int[] check=new int[hamsters.length()];
        int c=0,f=0;
        for(int i=0;i<hamsters.length();i++) {
            if(hamsters.charAt(i)=='H') {
                check[i]=2;
                f++;
                if(i>0 && check[i-1]==1) {
                    f--;
                    continue;
                }
                if(i<hamsters.length()-1 && hamsters.charAt(i+1)=='.') {
                    check[i+1]=1;
                    f--;
                    c++;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.' )
                {
                    check[i-1]=1;
                    f--;
                    c++;
                }
            }
        }
        if(f!=0) return -1;
      return c;
    }
}