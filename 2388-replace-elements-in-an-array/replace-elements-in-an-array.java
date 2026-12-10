class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n= nums.length;
        int p=operations.length;

        for(int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for(int i = 0; i < p; i++) {

            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int index = map.get(oldVal);

            nums[index] = newVal;

            map.remove(oldVal);
            map.put(newVal, index);
        }

        return nums;

















        //TLE
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int n= nums.length;
        // int p=operations.length;

        // for(int i = 0; i < p; i++) {

        //     int oldVal = operations[i][0];
        //     int newVal = operations[i][1];

        //     map.put(oldVal, newVal);

        //     for(int j = 0; j < n; j++) {
        //         if(nums[j] == oldVal) {
        //             nums[j] = map.get(oldVal);
        //             break;
        //         }
        //     }
        // }
        // return nums;













        // for(int i=0;i<p;i++){         
        //         map.put(operations[i][0],operations[i][1]);
        // }
        // int l=0;
        // for(int i=0;i<Math.max(n,p);i++){
        //     if(l==n)
        //     l=0;
        //     if(map.containsKey(nums[l])){
        //         nums[l]=map.get(nums[l]);
        //     }
        //     l++;
        // }
        // return nums;

    }
}