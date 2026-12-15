class Solution {
    public long maxProduct(int[] nums) {
       int n=nums.length;
       long max=-2147483647,smax=-2147483648;
       for(int i=0;i<n;i++){
        int p=Math.abs(nums[i]);
        if(max<p){
            smax=max;
            max=p;
        }
        else if(smax<p){
            smax=p;
        }
       }
       return max*smax*100000;
    }
}