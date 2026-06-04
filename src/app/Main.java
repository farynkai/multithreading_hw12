package app;

public class Main {

    public static void main(String[] args) {
        DataHandler dataHandler = new DataHandler(new DataRepository());

        Thread thread1 = new Thread(dataHandler::getOutput, "Thread 1");
        Thread thread2 = new Thread(dataHandler::getOutput, "Thread 2");

        thread1.start();
        thread2.start();
    }
}
