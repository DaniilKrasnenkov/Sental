package task4;

import java.time.LocalTime;

public class Test4 extends Thread{
    private final int seconds;

    public Test4(int seconds){
        if(seconds <= 0){
            throw new IllegalArgumentException("Интервал должен быть больше нуля");
        }
        this.seconds = seconds;
        setDaemon(true);
    }

    public void run(){
        while(!isInterrupted()){
            try {
                Thread.sleep(seconds * 1000L);
            }
            catch(InterruptedException exception){
                interrupt();
                return;
            }
            System.out.println(LocalTime.now().withNano(0));
        }
    }
}
