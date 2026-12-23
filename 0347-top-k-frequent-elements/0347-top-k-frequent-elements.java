class Solution {
class pair implements Comparable<pair>{
    int ele;
    int freq;
    pair(int ele,int freq){
        this.ele=ele;
        this.freq=freq;
    }
    public int compareTo(pair p){
        if(this.freq==p.freq) return this.ele-p.ele;
        return this.freq-p.freq;
    }
}
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int ele:nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        PriorityQueue<pair> pq=new PriorityQueue<>();
        for(int ele:map.keySet()){
            int fr=map.get(ele);
            pq.add(new pair(ele,fr));
            if(pq.size()>k) pq.remove();
        }
        int[] ans=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=pq.remove().ele;
        }
        return ans;
    }
}