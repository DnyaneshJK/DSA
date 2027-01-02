class Solution {
    public boolean validMountainArray(int[] arr) {
        int n=arr.length;
        int i=0;
        if(n<3) return false;
        for(i=0;i<n-2;i++){
            if(arr[i]<arr[i+1]){
                continue;
            } else{
                break;
            }
        }

        if(i==0 || i==n-1) return false;

        while(i<n-1){
            if(arr[i]>arr[i+1]){
                i++;
            } else{
                return false;
            }
        }
        return true;
    }
}