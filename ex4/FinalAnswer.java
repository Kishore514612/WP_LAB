import java.util.*;

public class FinalAnswer {

    public static String finalAnswers(String answers) {

        answers = answers.replaceAll("e", "b");
        answers = answers.replaceAll("E", "A");
        answers = answers.replaceAll("f", "c");
        answers = answers.replaceAll("F", "D");

        answers = answers.toLowerCase();

        return answers;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decoded answer string: ");
        String answers = sc.next();

        System.out.println(finalAnswers(answers));
    }
}