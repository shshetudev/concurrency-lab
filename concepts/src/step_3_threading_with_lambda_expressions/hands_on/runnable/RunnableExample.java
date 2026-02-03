package step_3_threading_with_lambda_expressions.hands_on.runnable;

public class RunnableExample {
    public static void main(String[] args) {
        executeTraditionalRunnable();
        executeLambdaRunnable();
    }

    public static void executeTraditionalRunnable() {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                int sum = 0;
                for (int i = 0; i < 10; i++) {
                    sum += i;
                    System.out.println("Traditional: " + sum);
                }
            }
        };
        new Thread(runnable).start();
    }

    public static void executeLambdaRunnable() {
        Runnable runnable = () -> {
            int sum = 0;
            for (int i = 0; i < 10; i++) {
                sum += i;
                System.out.println("Lambda: " + sum);
            }
        };
        new Thread(runnable).start();
    }
}
