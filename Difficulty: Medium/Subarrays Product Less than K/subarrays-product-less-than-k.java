class Solution {
    public int countSubarray(int[] arr, int k) {
        // code here
        if(k<=1){
            return 0;
        }
        int count=0;
        int product=1;
        int l=0;
        
        for(int r=0;r<arr.length;r++){
            product*=arr[r];
            while(product>=k){
                product/=arr[l];
                l++;
            }
            count+=r-l+1;
        }
        return count;
    }
}