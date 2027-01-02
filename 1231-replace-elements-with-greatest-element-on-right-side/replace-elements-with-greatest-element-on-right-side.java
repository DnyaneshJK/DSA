class Solution {
    public int[] replaceElements(int[] arr) {

        int n=arr.length;
        
        for(int i=0;i<n;i++){
            int j=i+1;
            int max=-1;
            while(j<n){
                if(arr[j]>max){
                    max=arr[j];
                }
                j++;
            }
            arr[i]=max;
        }
        return arr;
        
    }
}