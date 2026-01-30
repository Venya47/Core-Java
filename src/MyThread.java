public class MyThread extends Thread{
    MyThread(Runnable r) {
        super(r);   // VERY IMPORTANT
    }
    MyThread()
    {
    }
    @Override
    public void run() {
        for(int i=0;i<5;i++)
        System.out.println("My name is Venya");
    }
}
