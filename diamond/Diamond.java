import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    int diamondSize;
    Scanner scan = new Scanner(System.in);

    System.out.println("Enter a number for the size of the diamond:");
    diamondSize = scan.nextInt();
    scan.close();

    if (diamondSize <= 0) {
      System.out.println("Please enter a positive number.");
      return;
    }

    int middle = diamondSize /2;

    if (diamondSize %2 == 0){
      int evenStars = 1;
      int evenSpaces = diamondSize - evenStars;
      for (int row = 0; row < diamondSize + 1; row++){
        for (int i = 0; i < evenSpaces; i++) {
          System.out.print(" ");
        }
        for (int i = 0; i < evenStars; i++){
          if (i > 0){
            System.out.print(" ");
          }
          System.out.print("*");
        }
        System.out.println();

        if (row < middle) {
          if (row == 0) {
            evenSpaces--;
            evenStars++;
          } else {
            evenSpaces -= 2;
            evenStars += 2;
          }
        } else if (row < diamondSize) {
          if (row == diamondSize - 1) {
            evenSpaces++;
            evenStars--;
          } else {
            evenSpaces += 2;
            evenStars -= 2;
          }
        }
      }

    } else {
      int spaces = middle;
      int stars = 1;

      for (int row = 0; row < diamondSize; row++){
        for (int i = 0; i < spaces; i++){
          System.out.print(" ");
        }
        for (int i = 0; i< stars; i++){
          System.out.print("*");
        }
        System.out.println();

        if (row < middle) {
          spaces --;
          stars += 2;
        }else{
          spaces ++;
          stars-= 2;
        }
      }

    }

  }
}
