package task3;

import java.util.Queue;
import java.util.Random;

public class Produser implements Runnable{
    private final Queue<Integer> queue;
    private final Random random = new Random();

    Produser(Queue<Integer> queue){
        this.queue=queue;
    }

    public void run(){
        try{
            for(int i=0;i<20;i++){
                add();
            }
        }
        catch(InterruptedException exception){
            Thread.currentThread().interrupt();
        }
    }

    public void add() throws InterruptedException{
        synchronized(queue){
            while(queue.size() >= 5){
                queue.wait();
            }
            queue.add(random.nextInt(10));
            queue.notifyAll();
        }
    }
}
