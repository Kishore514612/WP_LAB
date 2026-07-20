import java.util.*;

public class DynamicSortStrings {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> list = new ArrayList<>();

        System.out.print("How many words do you want to add? ");
        int total = input.nextInt();
        input.nextLine(); // Consume the leftover newline character

        System.out.println("Enter your words:");
        for (int i = 0; i < total; i++) {
            list.add(input.nextLine());
        }

        System.out.println("\nOriginal list: " + list);
        
        // Sorting using Collections utility class
        Collections.sort(list);
        
        System.out.println("Alphabetically sorted list: " + list);
        input.close();
    }
}