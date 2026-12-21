import java.util.Scanner;

public class QuadraticEquationRoots{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter coefficient a: ");
        double a = sc.nextDouble();

        System.out.print("Enter coefficient b: ");
        double b = sc.nextDouble();

        System.out.print("Enter coefficient c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Invalid input: 'a' cannot be 0 for a quadratic equation.");
        } else {
            double D = b * b - 4 * a * c;

            if (D > 0) {
                double root1 = (-b + Math.sqrt(D)) / (2 * a);
                double root2 = (-b - Math.sqrt(D)) / (2 * a);
                System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", D);
                System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
            } else if (D == 0) {
                double root = -b / (2 * a);
                System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", D);
                System.out.printf("Root: %.2f%n", root);
            } else {
                System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", D);
            }
        }

        sc.close();
    }
}