class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int n : nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }

        for (int a : map.keySet()){
            if(map.get(a)==1){
                return a;
            }
        }
        return -1;
    }
}