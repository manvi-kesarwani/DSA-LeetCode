class Solution {
    public int minimumChairs(String s) {
        int n=s.length();
        int chair=0;
        int available=0;
        for(int i=0;i<=n-1;i++){
            if(s.charAt(i)=='E'){
               chair++;
               available= Math.max(available,chair);
            }
            else{
                chair--;
            }
        }
        return available;

    }
}