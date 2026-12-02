import java.util.Scanner;

public class Diamond {
  public static void main(String[] args) {

    Scanner scan = new Scanner(System.in);

    System.out.println("Enter a number: ");
    int input = scan.nextInt();

    if (input % 2 == 1){

      for (int i = 1; i <= input; i += 2){

        for (int j = 0; j < (input - i) / 2; j++){
          System.out.print(" ");
        }

        for (int k = 0; k < i; k++){
          System.out.print("*");
        }
        System.out.println();
      }

      for (int l = input - 2; l >= 1; l -= 2){

        for (int m = 0; m < (input - l) / 2; m++){
          System.out.print(" ");
        }

        for (int n = 0; n < l; n++){
          System.out.print("*");
        }
        System.out.println();
      }

    }

    if (input % 2 == 0){

      for (int o = 0; o < input - 1; o++){
        System.out.print(" ");
      }
      System.out.println("*");

      for (int p = 2; p <= input; p += 2){

        for (int q = 0; q < input - p; q++){
          System.out.print(" ");
        }

        for (int r = 0; r < p; r++){
          System.out.print("* ");
        }
        System.out.println();
      }

      for (int s = input - 2; s >= 2; s -= 2){

        for (int t = 0; t < input - s; t++){
          System.out.print(" ");
        }

        for (int u = 0; u < s; u++){
          System.out.print("* ");
        }
        System.out.println();
      }

      for (int v = 0; v < input - 1; v++){
        System.out.print(" ");
      }
      System.out.println("*");

    }

    scan.close();

  }
}

