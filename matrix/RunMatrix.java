import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int size = 0;

    while (size < 1) {
      System.out.print("\n\tPlease enter the size of your matrix: ");

      if (input.hasNextInt()) {
        size = input.nextInt();
      } else {
        input.next();
      }
    }

    input.close();

    Matrix matrix = new Matrix(size);

    System.out.println("\n\tPrinting matrix with default values:");
    matrix.printMatrix();

    System.out.print("\n\tPopulating matrix...");
    matrix.populateMatrix();
    System.out.println("matrix populated");

    System.out.println("\n\tPrinting matrix:");
    matrix.printMatrix();

    System.out.print("\n\tFlipping matrix...");
    matrix.flipMatrix();
    System.out.println("matrix flipped");

    System.out.println("\n\tPrinting flipped matrix:");
    matrix.printMatrix();
  }
}
