package step_3_threading_with_lambda_expressions.hands_on.callable;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class CallableExample {
    public static int[] array = IntStream.rangeClosed(0,5000).toArray();
    public static int total = IntStream.rangeClosed(0,5000).sum();

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Callable callable1 = () -> {
            int sum = 0;
            for (int i = 0; i <= 2500; i++) {
                sum += array[i];
            }
            return sum;
        };

        Callable callable2 = () -> {
            int sum = 0;
            for (int i = 2501; i <= 5000; i++) {
                sum += array[i];
            }
            return sum;
        };

        ExecutorService executor = Executors.newFixedThreadPool(2);
        List<Callable<Integer>> taskList = Arrays.asList(callable1, callable2);
        List<Future<Integer>> results = executor.invokeAll(taskList);

        int k = 0;
        int sum = 0;
        for (Future<Integer> result : results) {
            sum = sum + result.get();
            System.out.println("Sum" + ++k + " is: " + result.get());
        }
        System.out.println("Sum from the threads is: " + sum);
        System.out.println("Correct sum from IntStream.sum is: " + total);
        executor.shutdown();
    }
}
