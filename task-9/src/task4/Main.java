package task4;

public class Main {
    public static void main(String[] args) throws InterruptedException{
        Test4 thread = new Test4(2);
        thread.start();
        Thread.sleep(7000);
    }
}
