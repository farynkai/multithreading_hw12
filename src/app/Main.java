package app;

public class Main {

    public static void main(String[] args) {
        DataHandler dataHandler = new DataHandler();

        Thread thread1 = new Thread(new MyThread(dataHandler), "Thread 1");
        Thread thread2 = new Thread(new MyThread(dataHandler), "Thread 2");

        thread1.start();
        thread2.start();
    }
}
