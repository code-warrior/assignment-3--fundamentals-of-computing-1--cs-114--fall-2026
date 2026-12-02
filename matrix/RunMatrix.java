import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Please enter how big of a matrix you want: ");
    int userSize = scan.nextInt();

    Matrix matrix = new Matrix(userSize);
    
    System.out.println("This is a " + userSize + " by " + userSize + " matrix populated with only zeroes:");
    matrix.printMatrix();

    System.out.println("Now starting to populate matrix with values 1-" + userSize + "...");
    matrix.populateMatrix();
    System.out.println("Here is the newly populated matrix:");
    matrix.printMatrix();

    System.out.println("Now flipping matrix values, except the diagonal...");
    matrix.flipMatrix();
    System.out.println("Here is the flipped matrix:");
    matrix.printMatrix();

  }
}
