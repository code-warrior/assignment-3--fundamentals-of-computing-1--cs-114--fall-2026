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
    m.printMatrix(); // all 0s
    m.populateMatrix();
    m.printMatrix(); // 1 to size*size
    m.flipMatrix();
    m.printMatrix(); // flipped
    input.close();
  }
}
