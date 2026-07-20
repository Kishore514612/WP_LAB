import java.util.*;

public class addCLA{
    public static void main(String[] args){
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        int sum = num1 + num2;

        System.out.println("The sum using Command Line Arguments: " + sum);
        
    }
}