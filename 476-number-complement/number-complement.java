class Solution {
    public int findComplement(int num) {
    String bin=Integer.toBinaryString(num);
    StringBuilder sb=new StringBuilder();
    int n=bin.length();
    for(int i=0;i<n;i++){
        if(bin.charAt(i)=='0'){
            sb.append('1');
        }
        else{
            sb.append('0');
        }}
         return Integer.parseInt(sb.toString(), 2);
    }  
}