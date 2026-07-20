import java.util.*;

public class cpysubset{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("size:")
        int size = input.nextInt();

        int[] arr = new int[size];

        System.out.print("Elements:")

        for(int i=0; i<size; i++){
            arr[i] = input.nextInt();
        }

        System.out.print("Subset_size:")

        int subset_size = input.nextInt();
		if(subset_size>size){
			System.out.println("Outof Bounds!");
			return ;
		}	
		int[] subset = new int[subset_size];
		

        System.out.print("Start from?:")

		int start = input.nextInt();
		if(start>size || start+subset_size > size){
			System.out.println("Can't generate a subset by starting with an index " + start + "with size:" + size);
			return;
		}

		for(int i =start,j=0 ; j<subset_size ; j++,i++){
			subset[j] = arr[i];
		}
	
		for(int i : subset) System.out.println(i);
        
    }
}