package step_3_threading_with_lambda_expressions.hands_on.concatenate;

public class ConcatenateLambda {
    public static void main(String[] args) {
        ConcatenateInterface concatenateInterface = (str1, str2) -> str1 + " " + str2;
        String result = concatenateInterface.concatenateStrings("Hello", "Lambda!");
        System.out.println(result);
    }
}
