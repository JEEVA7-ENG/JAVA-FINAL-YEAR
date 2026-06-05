import java.util.Scanner;
class Practice {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = scan.nextLine();

        System.out.print("Enter Your Age: ");
        int age = scan.nextInt();

        System.out.print("Enter marks for M1: ");
        double m1 = scan.nextDouble();

        System.out.print("Enter marks for M2: ");
        double m2 = scan.nextDouble();

        System.out.print("Enter marks for M3: ");
        double m3 = scan.nextDouble();

        double average = (m1 + m2 + m3) / 3;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Average Marks: " + average);
    }
}