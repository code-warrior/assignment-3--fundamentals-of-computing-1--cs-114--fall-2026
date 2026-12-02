import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {

    int size;

    Scanner userInput = new Scanner(System.in);
    System.out.print("Enter a matrix size: ");
    size = userInput.nextInt();
    userInput.close();

    if (size < 0) {
      System.out.println("Please enter a positive number!");
    } else {

      Matrix matrix = new Matrix(size);

      matrix.printMatrixArray();
      System.out.println("the empty matrix");
      System.out.println("");
     
      matrix.fillMatrixArray();
      System.out.println("Pre Flipped Matrix:");
      matrix.printMatrixArray();
      System.out.println("");

      matrix.flipMatrixNumbers();
      System.out.println("Flipped matrix:");
      System.out.println(""); 

      matrix.printMatrixArray();

    }
  }
}
