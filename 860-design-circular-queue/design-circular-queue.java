class MyCircularQueue {
    int q[];
    int size;
    int f;
    int r;
    int count;

    public MyCircularQueue(int k) {
        q=new int[k];
        size=k;
        f=0;
        r=-1;
        count=0;
        
    }
    
    public boolean enQueue(int value) {
        if(isFull()){
            return false;
        }
        r=(r+1)%size;
        count++;
        q[r]=value;

        return true;
        
    }
    
    public boolean deQueue() {
        if(isEmpty()){
            return false;
        }
        f=(f+1)%size;
        count--;

        return true;
        
    }
    
    public int Front() {
       if(isEmpty()){
        return -1;
       }
       return q[f];
        
    }
    
    public int Rear() {
        if(isEmpty()){
            return -1;
        }
        return q[r];
        
    }
    
    public boolean isEmpty() {
        return count==0;
        
    }
    
    public boolean isFull() {
        return count==size;
        
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */