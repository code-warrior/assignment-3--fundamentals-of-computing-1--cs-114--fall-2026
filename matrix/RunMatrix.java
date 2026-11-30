import java.util.Scanner;
import helpers.Print;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int size = 0;

    Print.pln();
    while (size <= 0) {
      System.out.print("\tPlease enter the size of your matrix: ");
      if (scanner.hasNextInt()) {
        size = scanner.nextInt();
        if (size <= 0) {
          Print.pln("\tPlease enter a number greater than 0.");
        }
      } else {
        Print.pln("\tThat's not a valid number.");
        scanner.next();
      }
    }
    Print.pln();

    Matrix m = new Matrix(size);

    Print.pln("\tPrinting matrix with default values:");
    m.printMatrix();

    m.populateMatrix();

    Print.pln("\tPrinting matrix:");
    m.printMatrix();

    m.flipMatrix();

    Print.pln("\tPrinting flipped matrix:");
    m.printMatrix();

    scanner.close();
  }
}
