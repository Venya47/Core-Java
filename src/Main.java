        //DemoneVsUserThread();
       // MyThreadVsThread();
        //MyStackUsingThead();
        //MyStackUsingTheadAdvanced();
import java.util.Stack;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        MyStack st=new MyStack(3);
        Thread p1=new Thread(()->{

                System.out.println(st.push(10));
        });
        Thread p2=new Thread(()->{
                System.out.println(st.push(20));
                   });
        Thread p3=new Thread(()->{
                System.out.println(st.push(30));
        });
        Thread p4=new Thread(()->{
                System.out.println(st.push(40));
        });
        Thread p5=new Thread(()->{
                System.out.println(st.push(50));
        });
        Thread consumer=new Thread(()->{
                System.out.println(st.pop());
        });
        p1.start();
        p2.start();
        p3.start();
        p4.start();
        p5.start();
        Thread.sleep(2000);
        consumer.start();
        Thread.sleep(20000);
        st.display();
        p5.interrupt();
    }

    public static void DemoneVsUserThread() throws InterruptedException {
        System.out.println("Main Thread Started");
        Stack<Integer> st=new Stack<>();
        Thread t1=new Thread(()-> System.out.println(st.push(47)));
        Thread t2=new Thread(()-> System.out.println(st.push(100)));
        Thread t3=new Thread(()->{
            for(int i=0;i<20;i++)
            {
                st.push(i);
                try {
                Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println("Printing from Daemon Thread : "+st);
        });
        t3.setDaemon(true);
        t1.start();
        t2.start();
        t3.start();
        Thread.sleep(1000);
        System.out.println("Printing from Main Thread : "+st);
        System.out.println("Main Thread Ended");
    }
    public static void MyThreadVsThread() throws InterruptedException {
        Thread t1=new MyThread();
        Thread t2=new Thread(()->{
            System.out.println("Thread created by passing runnable");
        });
        t1.start();
        t2.start();
        Thread.sleep(3000);
        System.out.println("main ended");
    }
    public static void MyStackUsingThead()
    {
        MyStack st=new MyStack(3);
        Thread producer=new Thread(()->{
                System.out.println(st.push(30));
        });
        Thread consumer=new Thread(()->{
                System.out.println(st.pop());
        });
        Thread consumer2=new Thread(()->{

                System.out.println(st.pop());
        });
        Thread producer2=new Thread(()->{
                System.out.println(st.push(45));
        });
        producer.start();
        consumer.start();
        consumer2.start();
        producer2.start();
    }
}