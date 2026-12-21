package task3;

import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    public static void main(String[] args){
        Queue<Integer> queue = new ArrayDeque<>();
        Produser produser = new Produser(queue);
        Consumer consumer = new Consumer(queue);

        Thread thread1 = new Thread(produser);
        Thread thread2 = new Thread(consumer);

        thread1.start();
        thread2.start();
    }
}
