import java.util.Scanner;
public class reversearray {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = scan.nextInt();
        System.out.println("Enter the elements of array");
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("The reversed array is:");
        for(int i=n-1; i>=0; i--){
            System.out.print(arr[i] + " ");
    }
}
}
