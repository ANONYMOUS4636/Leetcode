class Solution {
class pair{
    TreeNode n;
    int a;
    pair(TreeNode n,int a){
        this.n=n;
        this.a=a;
    }
}
    public int amountOfTime(TreeNode root, int start) {
        Queue<pair> q=new LinkedList<>();
        HashMap<TreeNode,TreeNode> map=new HashMap<>();
        hash(root,map);
        TreeNode tar=find(root,start);
        HashSet<TreeNode> vis=new HashSet<>();
        q.add(new pair(tar,0));
        vis.add(tar);
        int ans=0;
        while(q.size()>0){
            pair temp=q.remove();
            ans=temp.a;
            if(temp.n.left!=null && !vis.contains(temp.n.left)){
                q.add(new pair(temp.n.left,temp.a+1));
                vis.add(temp.n.left);
                }
            if(temp.n.right!=null && !vis.contains(temp.n.right)){
                q.add(new pair(temp.n.right,temp.a+1));
                vis.add(temp.n.right);
                }
            if(map.containsKey(temp.n) && !vis.contains(map.get(temp.n))){
                q.add(new pair(map.get(temp.n),temp.a+1));
                vis.add(map.get(temp.n));
                }
        }
        return ans;
    }
    public void hash(TreeNode root,HashMap<TreeNode,TreeNode> map) {
        if(root==null) return;
        if(root.left!=null){
            map.put(root.left,root);
        }
        if(root.right!=null){
            map.put(root.right,root);
        }
        hash(root.left,map);
        hash(root.right,map);
    }
    public TreeNode find(TreeNode root,int tar){
        if(root==null) return null;
        if(root.val==tar) return root;
        TreeNode l=find(root.left,tar);
        TreeNode r=find(root.right,tar);
        if(l!=null) return l;
        return r;
    }
}