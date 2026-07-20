import java.util.*;

public class DynamicArrayConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Part 1: Array to List ---
        System.out.print("Enter size of initial array: ");
        int size = input.nextInt();
        input.nextLine(); 

        String[] userArray = new String[size];
        System.out.println("Fill your array:");
        for (int i = 0; i < size; i++) {
            userArray[i] = input.nextLine();
        }

        // Convert the dynamic array into a List layout
        List<String> convertedList = new ArrayList<>(Arrays.asList(userArray));
        System.out.println("-> Converted List: " + convertedList);

        
        // --- Part 2: List to Array ---
        List<String> userList = new ArrayList<>();
        System.out.print("\nNow let's build a new list. How many items? ");
        int listSize = input.nextInt();
        input.nextLine(); 

        System.out.println("Add items to your list:");
        for (int i = 0; i < listSize; i++) {
            userList.add(input.nextLine());
        }

        // Convert the dynamic list back into a raw array
        String[] convertedArray = userList.toArray(new String[0]);
        System.out.print("-> Converted Array: ");
        System.out.println(Arrays.toString(convertedArray));

        input.close();
    }
}