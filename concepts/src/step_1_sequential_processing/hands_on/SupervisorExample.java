package step_1_sequential_processing.hands_on;

public class SupervisorExample {
    public static void main(String[] args) {
        Worker worker1 = new Worker();
        Worker worker2 = new Worker();

        try {
            worker1.executeWork("Worker 1");
            worker2.executeWork("Worker 2");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
