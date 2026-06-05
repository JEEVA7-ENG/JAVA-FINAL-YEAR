import java.util.Scanner;
class Practice {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scan.nextInt();

        if (age >= 18) {
            System.out.println("You are eligible to vote.");
            if (age > 60) {
                System.out.println("You are a senior citizen.");
            }
        } else if (age > 0) {
            System.out.println("You are not eligible to vote.");
        } else {
            System.out.println("Invalid age entered.");
        }
    }
}