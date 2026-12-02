import java.util.Scanner;

public class Diamond {

  public static void main(String[] args) {

    Scanner scan = new Scanner(System.in);
    System.out.println("Please enter how big of a diamond you want: ");
    int diamondSize = scan.nextInt();
    
    int truncSize = diamondSize / 2;
    int evenSpacing = diamondSize;

    if(diamondSize % 2 == 0){
      for(int i = 1; i <= diamondSize; i += 2){
        if(i == 1){
          for(int spaces = diamondSize; spaces > 0; spaces--){
            System.out.print(" ");
          }
          
          System.out.println("*");
          i++;
          evenSpacing--;

        }

        for(int spaces = evenSpacing; spaces > 0; spaces--){
          System.out.print(" ");
        }

        for(int numOfAst = 1; numOfAst <= i; numOfAst++){
          System.out.print("* ");
        }

        System.out.println("");

        evenSpacing -= 2;

      }

      for(int i = (diamondSize - 2); i >= 0; i -=2){ 
        if(i == 0){
          for(int spaces = diamondSize; spaces > 0; spaces--){
            System.out.print(" ");
          }
          
          System.out.println("*");
          evenSpacing--;

        }

        for(int spaces = 1; spaces < (diamondSize - i + 2); spaces++){
          System.out.print(" ");
        }

        for(int numOfAst = 1; numOfAst <= i; numOfAst++){
          System.out.print("* ");
        }

        System.out.println("");

      }
    } 
    else{
      for(int i = 1; i <= (diamondSize - 2); i += 2){
        for(int spaces = truncSize; spaces > 0; spaces--){
          System.out.print(" ");
        }
        truncSize--;

        for(int numOfAst = 1; numOfAst <= i; numOfAst++){
          System.out.print("*");
        }

        System.out.println("");

      }

      for(int numOfAst = 1; numOfAst <= diamondSize; numOfAst++){
          System.out.print("*");
      }

      System.out.println("");

      for(int i = (diamondSize - 2); i >= 0; i -=2){
          for(int spaces = 1; spaces < diamondSize - i; spaces += 2){
            System.out.print(" ");
          }

          for(int numOfAst = 0; numOfAst <= (i - 1); numOfAst++){
            System.out.print("*");
          }

          System.out.println("");

      }
      
    }

  }

}