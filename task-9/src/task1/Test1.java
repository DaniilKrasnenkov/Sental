package task1;

public class Test1 implements Runnable{
    private boolean signal;

    public void run(){
        waitSignal();
        work();
    }

    public synchronized void work(){
        try {
            Thread.sleep(7000);
        }
        catch(InterruptedException exception){
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void waitSignal(){
        while (!signal){
            try {
                wait();
            }
            catch(InterruptedException exception){
                Thread.currentThread().interrupt();
            }
        }
    }

    public synchronized void sendSignal(){
        signal = true;
        notifyAll();
    }



}
