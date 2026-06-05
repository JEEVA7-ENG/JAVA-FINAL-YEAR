public class arraysorting {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        java.util.Arrays.sort(arr);
        int min = arr[0];
        int max = arr[n - 1];
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
    }
}
