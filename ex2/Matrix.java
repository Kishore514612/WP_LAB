import java.util.*;

public class Matrix{

    public static void Add(int rows,int cols,int[][] arr1, int[][]arr2){
        System.out.println("Addition result:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(arr1[i][j]+arr2[i][j] + " ");
            }
            System.out.println(" ");
        }

    }

    public static void multiply(int rows,int cols, int[][]arr1, int[][]arr2){
        for(int i =0 ; i<rows; i++){
            for(int j = 0; j<cols; j++){
                int result =0;
                for(int k=0; k<cols; k++){
                    result += (arr1[i][k] * arr2[k][j]);
                }
                System.out.print(result + " ");
            }
            System.out.println(" ");
        }
    } 

    public static void transpose(int rows,int cols, int[][]arr){
        for(int i = 0; i<cols; i++){
            for(int j = 0; j< rows; j++){
                System.out.print(arr[j][i]);
            }
            System.out.println();
        }

    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();        
        int cols = input.nextInt();

        int[][] arr1 = new int[rows][cols];

        System.out.print("Arr-1 elements:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                arr1[i][j] = input.nextInt();
            }
        }

        int[][] arr2 = new int[rows][cols];
        System.out.print("Arr-2 elements:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                arr2[i][j] = input.nextInt();
            }
        }
        Add(rows,cols,arr1,arr2);
        multiply(rows,cols,arr1,arr2);
        System.out.print("Transpose of 1 or 2?");
        int choice = input.nextInt();
        switch(choice){
            case 1:
                transpose(rows,cols,arr1);
                break;
            case 2:
                transpose(rows,cols,arr2);
                break;
            default : 
                System.out.print("Invalide choisce");
        }

        input.close();
    }
}