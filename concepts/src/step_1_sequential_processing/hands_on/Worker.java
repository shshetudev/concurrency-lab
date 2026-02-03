package step_1_sequential_processing.hands_on;

public class Worker {
    public void executeWork(String worker) throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            Thread.sleep(100);
            System.out.println(worker + " is executing task: " + i);
        }
    }
}
