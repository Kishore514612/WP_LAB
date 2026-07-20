import java.util.*;

public class Freq{
    public static void main(String[] args){
        HashMap<Integer,Integer> frequency = new HashMap<>();
        Scanner input = new Scanner(System.in);

        System.out.println("size:");
        int size = input.nextInt();
        int[] arr = new int[size];

        System.out.println("Elements:");
        for(int i=0; i<size; i++){
            arr[i] = input.nextInt();
            // frequency[arr[i]]++;
            frequency.put(arr[i],frequency.getOrDefault(arr[i],0)+1);
        }

        System.out.println("Frequency:");
        for(Map.Entry<Integer,Integer> entry : frequency.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        input.close();
    }
}