import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {
    int diamondSize;
    Scanner scan = new Scanner(System.in);

    System.out.println("Enter a number for the size of the diamond:");
    diamondSize = scan.nextInt();
    scan.close();

    System.out.println(diamondSize);

    if (diamondSize %2 == 0){


    } else {
      int [][] oddArray = new int[diamondSize][diamondSize];
      

    }

  }
}
