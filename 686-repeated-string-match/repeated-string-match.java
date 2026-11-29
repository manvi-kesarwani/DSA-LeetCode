class Solution {
    public int repeatedStringMatch(String a, String b) {
        int m = a.length();
        int n = b.length();
        int count = 0;
        StringBuilder sb = new StringBuilder();
        int limit=(n+m-1)/m+1;
        while(count<limit) {
            sb.append(a);
            count++;
            if(sb.toString().contains(b)) {
                return count;
            }
        }
        return -1;
    }
}