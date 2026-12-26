class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);
        }
        bulbs.clear();
        for(int key:mp.keySet()){
            if(mp.get(key)%2!=0){
                bulbs.add(key);
            }
        }
        Collections.sort(bulbs);
        return bulbs;
    }
}