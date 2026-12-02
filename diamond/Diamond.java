import java.util.Scanner;

public class Diamond {
  public static void CreateDiamond(int userInput, int curLoop) {
    int starTotal = 0;
    int spaceTotal = 0;

    if (userInput % 2 == 0){

    }
    else{

    }
  }
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int userinput = 0;

    System.out.println("|| Enter a number");
    userinput = input.nextInt();

    for (int i = 0; i < userinput + ((userinput % 2 == 0) ? 1 : 0); i++){
      CreateDiamond(userinput, i);
    }

    System.out.println("|| Program is completed!");

    input.close();
  }
}
