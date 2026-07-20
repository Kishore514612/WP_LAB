import java.util.*;

public class calc {

    public static int add(int a, int b){
        return a+b;
    }

    public static int sub(int a,int b){
        return a-b;
    }

    public static int mul(int a, int b){
        return a*b;
    }

    public static int div(int a, int b){
    if(b == 0){
        System.out.println("Cannot divide by zero.");
        return 0;
    }
    return a / b;    
}

    public static void main(String[] args) {
        Scanner i1 = new Scanner(System.in);
        System.out.println("Enter the varaible-1 : ");
        int var = i1.nextInt();
        // System.out.println(var + " is the variable");
        System.out.println("Enter the variable-2 : ");
        int var1 = i1.nextInt();
        int ans = 0;
        int option;
    do{
        System.out.println("====Calculator====\n");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");

        System.out.println("\n Enter the choice:");
        option = i1.nextInt();

        switch(option){

        case 1:
            ans = add(var,var1);
            break;
        case 2:
            ans = sub(var,var1);
            break;
        case 3:
            ans = mul(var,var1);
            break;
        case 4:
            ans = div(var,var1);
            break;
        case 5:
            System.out.println("Thank You...!!");
            return ;

}
        System.out.println("The answer is " + ans);
    }while(option!=5);
    }
}
