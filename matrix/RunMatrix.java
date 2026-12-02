import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {

    Scanner scan = new Scanner(System.in);

    System.out.println("Please enter the size of the matrix: ");
    int size = scan.nextInt();

    Matrix matrix = new Matrix(size);

    System.out.println("Your matrix is " + size + " x " + size);

    System.out.println("\nPrinting matrix with default values:");
    matrix.printMatrix();

    System.out.println("\nPopulating matrix...matrix populated");
    matrix.populateMatrix();

    System.out.println("\nPopulated matrix:");
    matrix.printMatrix();

    System.out.println("\nFlipping matrix...matrix flipped");
    matrix.flipAcrossDiagonal();

    System.out.println("\nPrinting flipped matrix:");
    matrix.printMatrix();

    scan.close();
  }
}
