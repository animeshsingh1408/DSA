class Solution {
    public List<Integer> intersection(int[][] nums) {
        int n=nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<nums[i].length;j++){
                if(map.containsKey(nums[i][j])){
                    map.put(nums[i][j],map.get(nums[i][j]) + 1);
                }
                else{
                    map.put(nums[i][j],1);
                }
            }
        }
        for(int key : map.keySet()){
            int p=map.get(key);
            if(p==n)
            list.add(key);
        }
        Collections.sort(list);
        return list;
    }
}