import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {

  Scanner userInputDiamondSize = new Scanner(System.in);
  System.out.println("Enter size of the diamond you wish to see: ");
  int dimentionsOfDiamond = userInputDiamondSize.nextInt();
  userInputDiamondSize.close();

  if(dimentionsOfDiamond < 0) {
    System.out.println("please enter a positive number!");
  } else {

    for(int i = 0; i < dimentionsOfDiamond; i++) {
      for(int blankSpace = 0; blankSpace < dimentionsOfDiamond - i; blankSpace++) {
        System.out.print(" ");
      }
      for(int star = 0; star < (2 * i + 1); star++) {
        System.out.print("*");
      }
      System.out.println();
    }
     for(int i = dimentionsOfDiamond - 2; i >= 0; i--) {
        for(int blankSpace = 0; blankSpace < dimentionsOfDiamond - i; blankSpace++) {
          System.out.print(" ");
        }
        for(int star = 0; star < (2 * i + 1); star++) {
          System.out.print("*");
        }
        System.out.println();
      }
    }
  }
}

