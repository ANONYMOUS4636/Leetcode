class Solution {
    public Node copyRandomList(Node head) {
        Node ans=new Node(-1);
        Node t1=ans;
        Node t2=head;
        while(t2!=null){
            Node n=new Node(t2.val);
            t1.next=n;
            t1=t1.next;
            t2=t2.next;
        }
        ans=ans.next;
        t1=ans;
        t2=head;
        HashMap<Node,Node> map=new HashMap<>();
        while(t2!=null){
            map.put(t2,t1);
            t1=t1.next;
            t2=t2.next;
        }
        t1=ans;
        t2=head;
        while(t2!=null){
            map.get(t2).random=map.get(t2.random);
            t2=t2.next;
        }
        return ans;
    }
}