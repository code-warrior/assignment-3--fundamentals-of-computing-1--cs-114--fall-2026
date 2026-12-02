import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter a number");
    int number = input.nextInt();

    if (number % 2 != 0) {
      int spaces = number/2;
      int stars = 1;
      for (int RowCounter = 1; RowCounter <= number/2+1; RowCounter++){
        for (int x = spaces; x > 0; x--)
          System.out.print(" ");

        for (int y = stars; y > 0; y--){
          System.out.print("*");
        }
        System.out.println();

        spaces--;
        stars += 2;
      }

      spaces = 1;
      stars = number - 2;

      for (int rowCounter = 1; rowCounter <= number/2+1; rowCounter++){
        for (int x = spaces; x > 0; x--){
          System.out.print(" ");
        }

        for (int y = stars; y > 0; y--){
          System.out.print("*");
        }
        System.out.println();

        spaces += 1;
        stars -= 2;
      }
    } else {

      int spaces = number - 1;
      int stars = 1;


      for (int rowCounter = 1; rowCounter <= number/2 + 1 ; rowCounter++){
        for (int x = spaces; x > 0; x--){
          System.out.print(" ");
        }

        for (int y = stars; y > 0; y--){
          System.out.print("*");
          if (y > 1){
            System.out.print(" ");
          }
        }

        System.out.println();

        if (rowCounter == 1){
          stars += 1;
          spaces -= 1;
        } else {
          stars += 2;
          spaces -= 2;
        }
      }

      if (number == 2) {
        stars = number - 1;
        spaces = 1;
      } else {
        stars = number - 2;
        spaces = 2;

      }

      for (int rowCounter = 1; rowCounter <= number/2; rowCounter++){
        for (int x = spaces; x > 0; x--){
          System.out.print(" ");
        }

        for (int y = stars; y > 0; y--){
          System.out.print("*");
          if (y > 1){
            System.out.print(" ");
          }
        }
        System.out.println();

        if (rowCounter == number/2 - 1){
          stars -= 1;
          spaces += 1;
        } else {
          stars -= 2;
          spaces += 2;
          }
      }
    }
    input.close();
  }
}
