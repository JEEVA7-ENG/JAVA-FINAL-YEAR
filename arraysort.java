import java.util.Scanner;


public class arraysort {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = scan.nextInt();
        }
        java.util.Arrays.sort(arr);
        System.out.println("Sorted array:");
        for (int i : arr) {
            System.out.println(i);
        }
    }
}