import java.util.Scanner;

public class RunMatrix {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter the size of your matrix: ");

        if (!input.hasNextInt()) {
            System.out.println("Please enter an integer.");
            input.close();
            return;
        }

        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Please enter an integer.");
        } else {
            Matrix matrixObject = new Matrix(size);

            System.out.println("\nPrinting matrix with default values:");
            matrixObject.printMatrix();

            System.out.print("\nPopulating matrix...");
            matrixObject.populateMatrix();
            System.out.println("matrix populated");

            System.out.println("\nPrinting matrix:");
            matrixObject.printMatrix();

            System.out.print("\nFlipping matrix...");
            matrixObject.flipMatrix();
            System.out.println("matrix flipped");

            System.out.println("\nPrinting flipped matrix:");
            matrixObject.printMatrix();
        }

        input.close();
    }
}
