class Solution {
    public boolean checkGoodInteger(int n) {
    int sub=0;
    while(n>0){
        int sum=n%10;
        sub+=sum*sum-sum;
        n=n/10;
        if(sub>=50){
            return true;
        }
    }
    return false;
    }
}