import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a size for your matrix: ");
    System.out.println();
    int size = input.nextInt();
    Matrix matrix = new Matrix(size);

    System.out.println("Printed mtrix with default values: ");
    matrix.printMatrix();
    System.out.println();
    System.out.println("Populating matrix...");
    matrix.populateMatrix();
    System.out.println();
    System.out.println("Printed matrix with populated values: ");
    matrix.printMatrix();

    System.out.println();
    System.out.println("Flipping matrix...");
    matrix.flipMatrix();
    System.out.println();
    System.out.println("Flipped matrix: ");
    matrix.printMatrix();
    input.close();
  }
  
}
