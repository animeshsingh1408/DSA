class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] parr=new long[n];
        parr[0]=nums[0];
        long[] sarr=new long[n];
        sarr[n-1]=nums[n-1];
        for(int i=1;i<n;i++){
            parr[i]=parr[i-1]+nums[i];
        }
        for(int i=n-2;i>=0;i--){
            sarr[i]=sarr[i+1]+nums[i];
        }

        long m=Long.MAX_VALUE;
        int ans=0;

        for(int i=0;i<n;i++){
            long avg1=parr[i]/(i+1);
            long avg2=0;
             if (i != n - 1) {
                avg2 = sarr[i + 1] / (n - i - 1);
            }
            long p=avg1-avg2;
             p=Math.abs(p);
            if(m>p){
                m=p;
                ans=i;
            }
        }
        return ans;

    }
}