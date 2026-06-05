import java.util.Scanner;

public class suminarray {
    public static void main(String[] args){
        Scanner scan = new Scanner (System.in);
        System.out.println("Enter the size of array");
        int n = scan.nextInt();
        System.out.println("Enter the elements of array");
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=scan.nextInt();
        }
        int sum = 0;
        for (int i=0; i<n; i++){ 
            sum += arr[i];
        }
        int avg = sum/n;
        System.out.println("The sum of array is: " + sum);
        System.out.println("The average of array is: " + avg);
    }
}