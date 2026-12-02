import java.util.Scanner;

public class RunMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print(
            "Enter a pos number for the matrix size: "
        );

        if (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid integer.");
            return;
        }

        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        Matrix matrix = new Matrix(size);

        System.out.println("\nMatrix filled with zeros:");
        matrix.printMatrix();

        matrix.populateMatrix();

        System.out.println("\nMatrix populated with values:");
        matrix.printMatrix();

        matrix.flipMatrix();

        System.out.println("\nMatrix after flipping across the diagonal:");
        matrix.printMatrix();
    }
}
