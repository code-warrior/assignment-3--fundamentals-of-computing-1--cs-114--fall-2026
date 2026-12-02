import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a number:");
    int n = input.nextInt();

    if (n % 2 == 1) {
      // Odd: no spaces between stars, 1, 3, 5, ... n, ... 3, 1
      for (int row = 0; row < n; row++) {
        int stars = (row <= n / 2) ? 2 * row + 1 : 2 * (n - 1 - row) + 1;
        int spaces = (n - stars) / 2;
        printRow(spaces, stars, "*");
      }
    } else {
      // Even: stars separated by spaces
      for (int row = 0; row < n; row++) {
        int stars = (row <= n / 2) ? 2 * row + 1 : 2 * (n - row) - 1;
        int spaces = (n - stars) / 2;
        printRow(spaces, stars, "*");
      }
    }
    input.close();
  }

  private static void printRow(int spaces, int stars, String unit) {
    for (int i = 0; i < spaces; i++) {
      System.out.print(" ");
    }
    for (int i = 0; i < stars; i++) {
      System.out.print(unit);
    }
    System.out.println();
  }
}
