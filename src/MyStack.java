import java.util.*;
public class MyStack {
    private int capasity,top;
    private List<Integer> list;
    MyStack(int c){
        capasity=c;
        top=-1;
        list=new ArrayList<>();
    }

    public synchronized boolean push(int x){
        //if(top==capasity-1)
        while(top==capasity-1) {
            try {
                this.wait();
            } catch (InterruptedException e) {
                System.out.println("Push Interrupted");
                return false;
            }
        }
        list.add(x);
        top++;
        this.notifyAll();
        return true;
    }
    public synchronized int pop() {
        //if(top==-1)
        while(top==-1) {
            try {
                this.wait();
            } catch (InterruptedException e) {
                System.out.println("Pop Interrupted");
                return -1;
            }
        }
        int a=list.remove(top);
        top--;
        this.notifyAll();
        return a;
    }
    public synchronized void display()
    {
        System.out.println(list);
    }
}
