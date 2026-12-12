class Solution {
    public int findPairs(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int ele:nums){
            if(map.containsKey(ele)){
                int f=map.get(ele);
                map.put(ele,f+1);
            }
            else map.put(ele,1);
        }
        int count=0;
        for(int ele:map.keySet()){
            if(k==0){
                if(map.get(ele)>=2) count++;
            }
            else{
                if(map.containsKey(ele+k)) count++;
            }
        }
        return count;
    }
}