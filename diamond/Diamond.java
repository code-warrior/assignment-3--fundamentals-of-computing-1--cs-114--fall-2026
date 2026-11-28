import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter a number:");
    int num = input.nextInt();
    int spaces = num/2;
    int stars = 1;


    for (int rowCounter = num; rowCounter >= num/2+1; rowCounter--){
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

    for (int rowCounter = num; rowCounter > num/2+1; rowCounter--){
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
    // input.close();
  }
}
