import java.util.*;

public class LargeSmall_arr{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		int size = input.nextInt();
		int[] arr = new int[size];

		for(int i=0; i<size; i++){
			arr[i] = input.nextInt();
		}

		int max = Arrays.stream(arr).max().getAsInt();
		int min = Arrays.stream(arr).min().getAsInt();
		
		System.out.println("Max: " + max + " | "+ "Min: " + min);
		input.close();
	}
}