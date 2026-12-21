import task1.Test1;

public class Main{
    public static void main(String[] args) throws InterruptedException{
        Test1 test1 = new Test1();
        Thread thread1 = new Thread(test1);
        Thread thread2 = new Thread(test1);
        System.out.println("thread2 " + thread2.getState());
        System.out.println("thread1 " + thread1.getState());
        thread1.start();
        thread2.start();
        System.out.println("thread1 " + thread1.getState());
        System.out.println("thread2 " + thread2.getState());
        System.out.println("thread1 " + thread1.getState());
        System.out.println("thread2 " + thread2.getState());
        test1.sendSignal();
        System.out.println("thread1 " + thread1.getState());
        System.out.println("thread2 " + thread2.getState());
        System.out.println("thread2 " + thread2.getState());
        System.out.println("thread1 " + thread1.getState());
        System.out.println("thread2 " + thread2.getState());
        System.out.println("thread1 " + thread1.getState());
        System.out.println("thread2 " + thread2.getState());
        thread1.join();
        thread2.join();
        System.out.println("thread1 " + thread1.getState());
        System.out.println("thread2 " + thread2.getState());

    }
}
