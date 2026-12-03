class Solution {
    public int numberOfSteps(int num) {
        int current_num=num;
        int count=0;
        while(current_num!=0){
        if(current_num%2==0){
            current_num=current_num/2;
        }
        else{
             current_num-=1;
        }
        count++;
        }
        return count;
    }
}