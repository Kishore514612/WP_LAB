import java.util.*;

public class DynamicListIteration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> list = new ArrayList<>();

        System.out.print("How many items are in your list? ");
        int total = input.nextInt();
        input.nextLine(); 

        System.out.println("Enter the items:");
        for (int i = 0; i < total; i++) {
            list.add(input.nextLine());
        }

        // Method 1: Traditional For Loop
        System.out.println("\n--- Method 1: Traditional For Loop ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("Index " + i + ": " + list.get(i));
        }

        // Method 2: Enhanced For Loop
        System.out.println("\n--- Method 2: Enhanced For Loop ---");
        for (String item : list) {
            System.out.println(item);
        }

        // Method 3: Iterator Object
        System.out.println("\n--- Method 3: Iterator ---");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        input.close();
    }
}