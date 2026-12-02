import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("||Enter the size of your matrix:");
    int userInput = input.nextInt();

    if (userInput > 0) {
      Matrix array = new Matrix(userInput);
      System.out.println("Your matrix size is " + userInput + "x" + userInput);

      System.out.println();
      System.out.println("Printing martix with default values:");
      array.printMatrix();

      System.out.println("Populating martix...");
      array.populateMatrix();

      System.out.println("Populating martix is completed!\nNow Printing...");
      array.printMatrix();

      System.out.println("Fliping the martix...");
      array.flipMatrix();

      System.out.println("Fliping martix is completed!\nNow Printing...");
      array.printMatrix();

      System.out.println("\n\u001B[32m" + "Completed: "+"\u001B[0m" + userInput + "x" + userInput + " matrix experiment is flipped!");
    }
    else {
      if (userInput == 0)
        System.out.println("\u001B[33m" + "Completed?: "+"\u001B[0m" + "I mean you got what you asked for..? a 0x0 Matrix...");
      else
        System.out.println("\u001B[31m" + "Error: "+"\u001B[0m" + "Negative numbers are invalid for this experiment!\nTry a postive number!");
    }


    input.close();
  }
}
