class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map =new HashMap<>();
        int n= edges.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<=1;j++){
                if(map.containsKey(edges[i][j])){
                    map.put(edges[i][j], map.get(edges[i][j])+1);
                }
                else
                map.put(edges[i][j],1);
            }
        }
        for(int key : map.keySet()){
            if(map.get(key)==n)
            return key;
        }
        return -1;
    }
}