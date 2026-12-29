class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int n:nums1){
            map.put(n,map.getOrDefault(n,0)+1);
        }
    int[] ans = new int[nums1.length];
    int k=0;

        for(int a : nums2){
            if(map.containsKey(a) && map.get(a)>0){
                ans[k]=a;
                k++;
               map.put(a,map.get(a)-1) ;
            }
        }
        return Arrays.copyOfRange(ans,0,k);
    }
}