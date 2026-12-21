package task2;

public class Test2 implements Runnable{
    private boolean signal;
    boolean t = true;

    public void run() {
        for (int i = 0; i<10; i++) {
            name();

        }
    }

    public synchronized void name(){
        String name = Thread.currentThread().getName();

        while ((name.equals("Thread-0") && !t) ||
                (name.equals("Thread-1") && t)) {
            try {
                wait();
            }
            catch(InterruptedException exception){
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(name);
        t = !t;
        notifyAll();
    }

}
