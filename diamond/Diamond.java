import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter a number: ");
    int n = input.nextInt();
    int topRows = (n + 1) / 2;

    for (int i = 1; i <= topRows; i++){
      int stars = (2 * i) - 1;

      if (stars > n){
        stars = n;
      }

      int spaces = (n - stars) / 2;

      for (int j = 0; j < spaces; j++){
        System.out.print("  ");
      }

      for (int j = 0; j < stars; j++){
        System.out.print("* ");
      }
      System.out.println();
    }
  }
}
