/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node d1=new Node(-1);
        Node t1=d1;
        Node t2=head;
        while(t2!=null){
            Node n=new Node(t2.val);
            t1.next=n;
            t1=t1.next;
            t2=t2.next;
        }
        Node ans=d1.next;
        t1=ans;
        t2=head;
        Node d2=new Node(-1);
        Node t3=d2;
        int i=0;
        while(t1!=null){
            if(i%2==0){
                t3.next=t2;
                t3=t3.next;
                t2=t2.next;
                i++;
            }
            else{
                t3.next=t1;
                t3=t3.next;
                t1=t1.next;
                i++; 
            }
        }
        t3=d2;
        t1=ans;
        t2=head;
        while(t2!=null){
            if(t2.random!=null)t1.random=t2.random.next;
            if(t1.next!=null)t1=t1.next.next;
            t2=t2.next.next;
        }
        Node da=new Node(-1);
        Node db=new Node(-1);
        t2=da;
        t1=db;
        t3=d2.next;
        while(t3!=null){
            t2.next=t3;
            t3=t3.next;
            t2=t2.next;
            t1.next=t3;
            t3=t3.next;
            t1=t1.next;
        }
        t2.next=null;
        return db.next;
    }
}