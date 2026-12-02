import java.util.Scanner;

public class Diamond {
  public static void CreateDiamond(int userInput, int curLoop) {
    int starTotal = 0;
    int spaceTotal = 0;

    if (userInput % 2 == 0){
      if (curLoop == 0 || curLoop == userInput)
        starTotal = 1;
      else if (curLoop <= (userInput/2))
        starTotal = curLoop * 2;
      else
        starTotal = (userInput - curLoop) * 2;
    }
    else{
      int center = userInput / 2;

      starTotal = (center - (int) Math.abs(center - curLoop)) * 2 + 1;
    }

    spaceTotal = (userInput - starTotal) / ((userInput % 2 != 0) ? 2 : 1);

    System.out.println(" ".repeat(spaceTotal) + ((userInput % 2 != 0) ? "*".repeat(starTotal) : "* ".repeat(starTotal)));
  }
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int userinput = 0;
    String userComfirmation = "";
    boolean finished = false;

    while (finished != true) {
      System.out.println("|| Enter a number");
      userinput = input.nextInt();

      for (int i = 0; i < userinput + ((userinput % 2 == 0) ? 1 : 0); i++){
        CreateDiamond(userinput, i);
      }

      System.out.println("|| Do you want try another number?\n|| type " + "\u001B[32m" + "y" + "\u001B[0m" + " else type any other character");
      userComfirmation = input.next();
      finished = (userComfirmation == "y") ? false : true;
    }

    System.out.println("|| Program is completed!");

    input.close();
  }
}
