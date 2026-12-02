import java.util.Scanner;


public class Diamond {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Enter a number");

    int size = scan.nextInt();

    if (size % 2 == 0) {
      printEvenDiamond(size);
    } else {
      printOddDiamond(size);
    }
  }


  private static void printOddDiamond(int size) {
    int middleRow = size / 2;

    for (int row = 0; row < size; row++) {
      int distanceFromMiddle = Math.abs(middleRow - row);
      int starCount = size - 2 * distanceFromMiddle;

      printSpaces(distanceFromMiddle);

      for (int star = 0; star < starCount; star++) {
        System.out.print("*");
      }

      System.out.println();
    }
  }

  
  private static void printEvenDiamond(int size) {
    int middleRow = size / 2;

    for (int row = 0; row <= size; row++) {
      int distanceFromMiddle = Math.abs(middleRow - row);
      int starCount = Math.max(1, size - 2 * distanceFromMiddle);

      printSpaces(size + 1 - starCount);
      System.out.print("*");

      for (int star = 1; star < starCount; star++) {
        System.out.print(" *");
      }

      System.out.println();
    }
  }

  private static void printSpaces(int count) {
    for (int space = 0; space < count; space++) {
      System.out.print(" ");
    }
  }
}
