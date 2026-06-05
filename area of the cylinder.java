import java.util.Scanner;
class Practice {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the radius of the cylindrical tank: ");
        double radius = scan.nextDouble();

        System.out.print("Enter the height of the cylindrical tank: ");
        double height = scan.nextDouble();

        double circumference = 2 * Math.PI * radius;
        System.out.println("Circumference of the tank: " + circumference);
    }
}