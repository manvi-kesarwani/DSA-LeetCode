class Solution {
    public boolean areSentencesSimilar(String s1, String s2) 
    {
        String[] a = s1.split(" ");
        String[] b = s2.split(" ");
        int i = 0, j = 0;
        int n = a.length, m = b.length;
        while(i < n && i < m && a[i].equals(b[i]))
            i++;

        while(j < n-i && j < m-i &&
              a[n-1-j].equals(b[m-1-j]))
            j++;
        return i+j == Math.min(n,m);
    }
}