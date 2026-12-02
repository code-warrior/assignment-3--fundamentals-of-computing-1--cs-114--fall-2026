import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
Scanner scan = new Scanner(System.in);

        System.out.println("Enter a positive number for the size of the matrix");

        int size = scan.nextInt();
        Matrix matrix = new Matrix(size);

        matrix.printMatrix();
        matrix.populateMatrix();
        matrix.printMatrix();
        matrix.flipMatrix();
        matrix.printMatrix();
    }
}
