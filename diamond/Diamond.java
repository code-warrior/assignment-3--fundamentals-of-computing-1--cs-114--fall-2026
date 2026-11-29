import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter a number: ");
    int n = input.nextInt();

    int topRows;

    if (n % 2 == 0){
      topRows = (n / 2) + 1;
    } else {
      topRows = (n + 1) / 2;
    }

    for (int i = 1; i <= topRows; i++){

      int stars;

      if (n % 2 == 0){
        if (i == 1){
          stars = 1;
        } else {
          stars = 2 * (i - 1);
        }
      } else {
        stars = (2 * i) - 1;
      }

      int spaces = (n - stars) / 2;

      for (int j = 0; j < spaces; j++){
        System.out.print("  ");
      }

      if (n % 2 == 0 && stars == 1){
        System.out.print(" ");
      }

      for (int j = 0; j < stars; j++){
        System.out.print("* ");
      }
      System.out.println();
    }

    for (int i = topRows - 1; i >= 1; i--){
      int stars;

      if (n % 2 == 0){
        if (i == 1){
          stars = 1;
        } else{
          stars = 2 * (i - 1);
        }
      } else {
        stars = (2 * i) - 1;
      }

      int spaces = ( n - stars) / 2;

      for (int j = 0; j < spaces; j++){
        System.out.print("  ");
      }

      if (n % 2 == 0 && stars == 1){
        System.out.print(" ");
      }

      for (int j = 0; j < stars; j++){
        System.out.print("* ");
      }
      System.out.println();
    }
  }
}
