import java.util.*;

public class DynamicRemoveOccurrences {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> list = new ArrayList<>();

        System.out.print("Enter total number of elements: ");
        int total = input.nextInt();
        input.nextLine(); // Clear scanner buffer

        System.out.println("Enter the elements:");
        for (int i = 0; i < total; i++) {
            list.add(input.nextLine());
        }

        System.out.println("\nCurrent List: " + list);

        System.out.print("\nEnter the specific element you want to completely remove: ");
        String target = input.nextLine();

        // Dynamically drops every element that matches the target word
        list.removeIf(element -> element.equalsIgnoreCase(target));

        System.out.println("Updated List: " + list);
        input.close();
    }
}