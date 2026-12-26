class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       Collections.sort(bulbs);
        ArrayList<Integer> list = new ArrayList<>();
        int c=1;
        int n=bulbs.size();
        if(n==1){
     list.add(bulbs.get(0));
     return list;
        }

        for(int i=0;i<bulbs.size()-1;i++){
            if(bulbs.get(i)==bulbs.get(i+1)){
                c++;
            }
            else{
                if(c%2!=0)
                list.add(bulbs.get(i));
                c=1;
            }
        }
        // int n=bulbs.size();
        if(bulbs.get(n-1)!=bulbs.get(n-2)){
            list.add(bulbs.get(n-1));
        }
        else{
             if(c%2!=0)
                list.add(bulbs.get(n-1));
        }
        return list;
    }
}