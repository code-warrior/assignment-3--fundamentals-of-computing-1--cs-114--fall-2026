import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter a number");
    int num = input.nextInt();

    if (num % 2 != 0) {
      int spaces = num/2;
      int stars = 1;
      for (int rowCounter = 1; rowCounter <= num/2+1; rowCounter++){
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
      stars = num - 2;

      for (int rowCounter = 1; rowCounter <= num/2+1; rowCounter++){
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

      int spaces = num - 1;
      int stars = 1;


      for (int rowCounter = 1; rowCounter <= num/2 + 1 ; rowCounter++){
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

      if (num == 2) {
      stars = num - 1;
      spaces = 1;
      } else {
        stars = num - 2;
        spaces = 2;

      }

      for (int rowCounter = 1; rowCounter <= num/2; rowCounter++){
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

        if (rowCounter == num/2 - 1){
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
