import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.println("Enter a positive number:");
    int size = input.nextInt();

    while (size <= 0) {
      System.out.println("Enter a positive number:");
      size = input.nextInt();
    } else {
    Matrix matrixObject = new Matrix(size);

    System.out.println("\nPrinting matrix with default values:");
   matrixObject.populateMatrix();

    System.out.println("\nPopulated matrix:");
    matrixObject.populateMatrix();
    System.out.println("matrix populated");

    System.out.println("\nPrinting matrix:");
    matrixObject.printMatrix(); 
    
    System.out.println("Flipped Matrix...");
    matrixObject.flipMatrix();
    System.out.println("matrix flipped");

    System.out.println("\nPrinting flipped matrix:");
    matrixObject.printMatrix();
    }

    input.close();
  }
}
