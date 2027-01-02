class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);
        if (Character.isDigit(ch)) {
        // list.add(ch - '0');
        int d = ch - '0';
        if(!list.contains(d)){
            list.add(d);
        }
        }
        }
         Collections.sort(list);
        if(list.size()<2){
            return -1;
        }
        return list.get(list.size()-2);
    }
}