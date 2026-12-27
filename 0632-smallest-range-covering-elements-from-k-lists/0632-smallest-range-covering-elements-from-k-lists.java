class Solution {
class triplet implements Comparable<triplet>{
    int i;
    int j;
    int val;
    triplet(int i,int j,int val){
        this.i=i;
        this.j=j;
        this.val=val;
    }
    public int compareTo(triplet t){
        return this.val-t.val;
    }
}
    public int[] smallestRange(List<List<Integer>> mat) {
        int[] ans=new int[2];
        PriorityQueue<triplet> pq=new PriorityQueue<>();
        int r=Integer.MIN_VALUE;
        for(int i=0;i<mat.size();i++){
            if(r<mat.get(i).get(0)) r=mat.get(i).get(0);
            pq.add(new triplet(i,0,mat.get(i).get(0)));
        }
        int min=0;
        int max=Integer.MAX_VALUE;
        while(true){
            triplet t=pq.peek();
            if((r-t.val)<(max-min)){
                max=r;
                min=t.val;
            }
            pq.remove();
            if(t.j+1>=mat.get(t.i).size()) break;
            pq.add(new triplet(t.i,t.j+1,mat.get(t.i).get(t.j+1)));
            if(mat.get(t.i).get(t.j+1)>r) r=mat.get(t.i).get(t.j+1);
        }
        ans[0]=min;
        ans[1]=max;
        return ans;
    }
}