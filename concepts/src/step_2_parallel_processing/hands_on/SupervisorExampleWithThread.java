package step_2_parallel_processing.hands_on;


public class SupervisorExampleWithThread {
    public static void main(String[] args) {
        ParallelWorker worker1 = new ParallelWorker();
        ParallelWorker worker2 = new ParallelWorker();

        worker1.start();
        worker2.start();
    }
}
