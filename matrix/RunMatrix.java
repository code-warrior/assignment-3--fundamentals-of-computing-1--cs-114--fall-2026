import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    int size;
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter a positive number for the size of the matrix:");
    size = scan.nextInt();
    scan.close();
    Matrix matrix = new Matrix(size);
    matrix.printMatrix();
    matrix.populateMatrix();
    matrix.flipMatrix();
  }
}
