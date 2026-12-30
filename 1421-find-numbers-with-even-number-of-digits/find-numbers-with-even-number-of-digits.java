class Solution {

    public boolean find(int i){
        int d=0;
        while(i!=0){
            i=i/10;
            d++;
        }
        return d%2==0;
    }

    public int findNumbers(int[] nums) {
        int c=0;
        for(int i:nums){
            if(find(i)){
                c++;
            }
        }
        return c;
    }
}