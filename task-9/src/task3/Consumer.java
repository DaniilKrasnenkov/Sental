package task3;

import java.util.Queue;

public class Consumer implements Runnable{
    private final Queue<Integer> queue;

    Consumer(Queue<Integer> queue){
        this.queue=queue;
    }

    public void run(){
        try{
            for(int i=0;i<20;i++){
                read();
            }
        }
        catch(InterruptedException exception){
            Thread.currentThread().interrupt();
        }
    }

    public void read() throws InterruptedException{
        synchronized(queue){
            while(queue.isEmpty()){
                queue.wait();
            }
            System.out.println(queue.remove());
            queue.notifyAll();
        }
    }
}
