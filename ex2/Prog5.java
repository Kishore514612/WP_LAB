import java.util.Scanner;

public class Prog5 {

    public static int[] merge(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] mergedArray = new int[n1 + n2];

        int i = 0; // Pointer for arr1
        int j = 0; // Pointer for arr2
        int k = 0; // Pointer for mergedArray

        // Step 1: Compare elements from both arrays and merge them in order
        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                mergedArray[k] = arr1[i];
                i++;
            } else {
                mergedArray[k] = arr2[j];
                j++;
            }
            k++;
        }

        // Step 2: If there are leftover elements in arr1, copy them over
        while (i < n1) {
            mergedArray[k] = arr1[i];
            i++;
            k++;
        }

        // Step 3: If there are leftover elements in arr2, copy them over
        while (j < n2) {
            mergedArray[k] = arr2[j];
            j++;
            k++;
        }

        return mergedArray;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input for Array 1
        System.out.print("Enter size of first sorted array: ");
        int size1 = input.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("Enter elements (must be in sorted order):");
        for (int i = 0; i < size1; i++) {
            arr1[i] = input.nextInt();
        }

        // Input for Array 2
        System.out.print("Enter size of second sorted array: ");
        int size2 = input.nextInt();
        int[] arr2 = new int[size2];
        System.out.println("Enter elements (must be in sorted order):");
        for (int i = 0; i < size2; i++) {
            arr2[i] = input.nextInt();
        }

        // Merge arrays
        int[] result = merge(arr1, arr2);

        // Print the result
        System.out.println("\n--- Merged Sorted Array ---");
        for (int element : result) {
            System.out.print(element + " ");
        }
        System.out.println();

        input.close();
    }
}