class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String[] w1 = sentence1.split(" ");
        String[] w2 = sentence2.split(" ");
        int n = w1.length;
        int m = w2.length;
        int prefix = 0;
        while (prefix < n && prefix < m && w1[prefix].equals(w2[prefix])) {
            prefix++;
        }
        int suffix = 0;
        while (suffix < n - prefix && suffix < m - prefix
                && w1[n - 1 - suffix].equals(w2[m - 1 - suffix])) {
            suffix++;
        }
        return prefix + suffix == Math.min(n, m);
    }
}