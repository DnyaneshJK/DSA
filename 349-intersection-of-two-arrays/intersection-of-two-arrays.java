class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for(int n : nums1){
            set.add(n);
        }

        int[] ans = new int[set.size()];
        int k=0;
        for(int a : nums2){
            if(set.contains(a)){
                ans[k]=a;
                set.remove(a);
                k+=1;
            }
        }
    return Arrays.copyOfRange(ans,0,k);
    }
}