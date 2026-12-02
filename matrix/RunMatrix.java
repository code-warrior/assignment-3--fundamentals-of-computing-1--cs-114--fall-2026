import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
Scanner scan = new Scanner(System.in);

        System.out.println("Please enter the size of your matrix");

        int size = scan.nextInt();
        Matrix matrix = new Matrix(size);

        matrix.printMatrix();
        matrix.populateMatrix();
        matrix.printMatrix();
        matrix.flipMatrix();
        matrix.printMatrix();
    }
}
