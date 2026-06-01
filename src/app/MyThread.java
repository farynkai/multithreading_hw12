package app;

public class MyThread implements Runnable {
    private final DataHandler dataHandler;

    public MyThread(DataHandler dataHandler) {
        this.dataHandler = dataHandler;
    }

    @Override
    public void run() {
        dataHandler.getOutput();
    }
}

