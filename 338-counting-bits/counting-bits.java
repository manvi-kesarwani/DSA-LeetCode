class Solution {
    public int[] countBits(int n) {
        int ans[]=new int[n+1];
        for(int i=0;i<=n;i++){
        int count =ans[i >> 1] + (i & 1);
        ans[i]=count;
        }
        return ans;
    }
}