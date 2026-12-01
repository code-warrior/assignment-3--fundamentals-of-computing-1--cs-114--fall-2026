import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.println("Enter a positive number:");
    int size = input.nextInt();

    while (size <= 0) {
      System.out.println("Please enter a positive number:");
      size = input.nextInt();
    }
    Matrix myMatrix = new Matrix(size);

    System.out.println("Original Matrix:");
    myMatrix.populateMatrix();
    myMatrix.printMatrix();

    System.out.println("Populated Matrix:");
    myMatrix.populateMatrix();
    myMatrix.printMatrix();

    System.out.println("Flipped Matrix:");
    myMatrix.flipMatrix();
    myMatrix.printMatrix();

    input.close();
  }
}
