import java.util.Scanner;
class Practice {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter student's mark: ");
        int mark = scan.nextInt();

        if (mark >= 90 && mark <= 100) {
            System.out.println("Excellent");
        } else if (mark >= 75 && mark <= 89) {
            System.out.println("Very Good");
        } else if (mark >= 50 && mark <= 74) {
            System.out.println("Pass");
        } else if (mark >= 0 && mark < 50) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid mark entered.");
        }
    }
}