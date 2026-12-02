import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int size = 0;

    while (size < 1) {
      System.out.println("Enter a number");

      if (input.hasNextInt()) {
        size = input.nextInt();
      } else {
        input.next();
      }
    }

    input.close();

    if (size % 2 == 0) {
      printEvenDiamond(size);
    } else {
      printOddDiamond(size);
    }
  }

  /*
   * Odd diamonds use solid rows that grow by two stars per row until the
   * middle row is as wide as the input, then shrink back to a single star.
   */
  private static void printOddDiamond(int size) {
    for (int stars = 1; stars <= size; stars += 2) {
      printRow((size - stars) / 2, stars, "");
    }

    for (int stars = size - 2; stars >= 1; stars -= 2) {
      printRow((size - stars) / 2, stars, "");
    }
  }

  /*
   * Even diamonds use stars separated by spaces. A single star caps the top
   * and bottom, and the rows in between grow by two stars until the middle
   * row holds as many stars as the input, then shrink back.
   */
  private static void printEvenDiamond(int size) {
    printRow(size, 1, " ");

    for (int stars = 2; stars <= size; stars += 2) {
      printRow(size + 1 - stars, stars, " ");
    }

    for (int stars = size - 2; stars >= 2; stars -= 2) {
      printRow(size + 1 - stars, stars, " ");
    }

    printRow(size, 1, " ");
  }

  private static void printRow(int leadingSpaces, int stars, String gap) {
    for (int space = 0; space < leadingSpaces; space++) {
      System.out.print(" ");
    }

    for (int star = 0; star < stars; star++) {
      if (star > 0) {
        System.out.print(gap);
      }

      System.out.print("*");
    }

    System.out.println();
  }
}
