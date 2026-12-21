package task2;

public class Main {
    public static void main(String[] args) {

        Test2 test2 = new Test2();
        Thread thread1 = new Thread(test2);
        Thread thread2 = new Thread(test2);

        thread1.start();
        thread2.start();
    }
}
