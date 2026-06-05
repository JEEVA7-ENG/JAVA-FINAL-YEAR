import java.util.Scanner;
class Practice {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter minutes: ");
        int minutes = scan.nextInt();

        int seconds = minutes * 60;
        System.out.println("Seconds: " + seconds);
    }
}