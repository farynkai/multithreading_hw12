package app;

public class DataHandler {

    private final DataRepository dataRepository;

    public DataHandler(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    public void getOutput() {
        String[] fruits = dataRepository.getData();
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (String fruit : fruits) {
            sb.append(String.format("(%d) %s ", count++, fruit));
        }
        System.out.println(Thread.currentThread().getName() + ": " + sb);
    }
}
