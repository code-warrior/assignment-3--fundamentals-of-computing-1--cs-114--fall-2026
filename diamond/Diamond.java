import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int dimensions = input.nextInt();
    //Odd input star
    if(dimensions % 2 != 0){
      //Top of star
      for(int row = 1; row < dimensions; row+=2){
        for(int space = 0; space < (dimensions-row)/2; space++){
            System.out.print(" ");
          }
        for(int starCount = 1; starCount <= row; starCount++){
          System.out.print("*");
        } 
        System.out.println();
      }
      //Bottom of star
      for(int row = dimensions; row > 0; row-=2){
        for(int space = 0; space < (dimensions-row)/2; space++){
          System.out.print(" ");
        }
        for(int starCount = 1; starCount <= row; starCount++){
          System.out.print("*");
        } 
        System.out.println();
      }
    }

    //Even input star 
    if(dimensions % 2 == 0){
      //Top of star
      for(int topStarSpace = 1; topStarSpace < dimensions; topStarSpace++){
        System.out.print(" ");  
      }  
      System.out.print("*");
      for(int row = 1; row < dimensions; row+=2){
        for(int space = 0; space <= (dimensions-row); space++){
          System.out.print(" ");
          }
        for(int starCount = 1; starCount <= row-1; starCount++){
          System.out.print("* ");
        } 
        System.out.println();
      }
      //Bottom of star
      for(int row = dimensions; row > 0; row-=2){
        for(int space = 1; space <= (dimensions-row)/2; space++){
          System.out.print("  ");
          }
        for(int starCount = 1; starCount <= row; starCount++){
          System.out.print("* ");
        } 
        System.out.println();
      }
      for(int bottomStarSpace = 1; bottomStarSpace < dimensions; bottomStarSpace++){
        System.out.print(" ");  
      }  
      System.out.print("*");
    }
    input.close();
  }
}
