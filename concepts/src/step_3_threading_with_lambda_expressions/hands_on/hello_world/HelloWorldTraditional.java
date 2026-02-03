package step_3_threading_with_lambda_expressions.hands_on.hello_world;

public class HelloWorldTraditional implements HelloWorldInterface {
    @Override
    public String sayHelloWorld() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        HelloWorldTraditional helloWorld = new HelloWorldTraditional();
        System.out.println(helloWorld.sayHelloWorld());
    }
}
