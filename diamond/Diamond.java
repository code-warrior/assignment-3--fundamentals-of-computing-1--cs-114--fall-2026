import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {

  Scanner userInputDiamondSize = new Scanner(System.in);
  System.out.println("Enter size of the diamond you wish to see: ");
  int dimentionsOfDiamond = userInputDiamondSize.nextInt();

  if(dimentionsOfDiamond < 0) {
    System.out.println("please enter a positive number!");
  }

  

  

  }
}
