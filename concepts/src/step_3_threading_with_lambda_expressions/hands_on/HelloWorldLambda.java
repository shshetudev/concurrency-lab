package step_3_threading_with_lambda_expressions.hands_on;

public class HelloWorldLambda {
    public static void main(String[] args) {
        HelloWorldInterface helloWorldInterface = () -> "Hello World!";
        System.out.println(helloWorldInterface.sayHelloWorld());
    }
}
