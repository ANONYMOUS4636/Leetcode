class MedianFinder {
    PriorityQueue<Integer> one=new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> two=new PriorityQueue<>();
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(one.size()==0 && two.size()==0) one.add(num);
        else if(one.size()>0 && num>=one.peek()){
            two.add(num);
            if(two.size()-one.size()>1) one.add(two.remove());
        }
        else if(one.size()>0 && num<one.peek()){
            one.add(num);
            if(one.size()-two.size()>1) two.add(one.remove());
        }
    }
    
    public double findMedian() {
        if(one.size()>two.size()) return one.peek();
        else if(one.size()<two.size()) return two.peek();
        return (one.peek()+two.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */