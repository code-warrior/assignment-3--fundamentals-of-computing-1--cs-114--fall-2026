import java.util.Scanner;
import helpers.Print;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    Print.p("Enter a positive number for the size of the matrix");
    int size = input.nextInt();

    while (size <= 0) {
      Print.p("Please enter a number greater than 0");
      size = input.nextInt();
    }

    Matrix matrix = new Matrix(size);
    matrix.printMatrix();
    Print.p();

    matrix.populateMatrix();
    matrix.printMatrix();
    Print.p();

    matrix.flipMatrix();
    matrix.printMatrix();

    input.close();
  }
}
