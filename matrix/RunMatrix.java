import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int size;
    do {
      System.out.println("Enter a positive number");
      size = input.nextInt();
    } while (size <= 0);

    Matrix m = new Matrix(size);
    m.printMatrix();
    m.populateMatrix();
    m.printMatrix();
    m.flipMatrix();
    m.printMatrix();
    input.close();
  }
}
