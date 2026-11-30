import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.println("Enter a number");
    int size = input.nextInt();

    if (size <= 0) {
      System.out.println("Please enter a positive number.");
      return;
    }
    for (int row = 0; row < size; row++) {

      int stars;

      if (size % 2 == 1) {

        int middle = size / 2;
        int distance = Math.min(row, size - 1 - row);

        stars = (distance * 2) + 1;

        int spaces = (size - stars) / 2;

        for (int i = 0; i < spaces; i++)
          System.out.print(" ");

        for (int i = 0; i < stars; i++)
          System.out.print("*");
      } else {

        if (row <= size / 2) {
          stars = (row == 0) ? 1 : row * 2;
        } else {
          stars = (size - row) * 2;
        }
        int spaces = (size - stars) / 2;
      }
      for (int i = 0; i < spaces; i++)
        System.out.print(" ");
    }
    for (int i = 0; i < stars; i++)
      System.out.print("*");
    System.out.println();

  }
}
