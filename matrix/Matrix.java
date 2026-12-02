//package helpers;
//import helpers.CLIColors;
//import helpers.Print;
public class Matrix {
  public static final String ANSI_YELLOW = "\u001B[33m";
  public static final String ANSI_RESET = "\u001B[0m";
  public int[][] matrix = new int[0][0];
  public Matrix(int size){
    if (size >= 1){
      matrix = new int[size][size];
      System.out.println("The size of your matrix is " + size + " x " + size);
      System.out.println();
    }     
  }   
        
  private void swap(int x1, int y1, int x2, int y2){
    /*for(int row = 0; row < matrix.length; row++){
      for(int column = 0; column < matrix.length; column++){*/
    if(y1 == matrix.length-y2-1){
      int temporaryValue = matrix[x1][y1];
      matrix[x1][y1] = matrix[x2][y2];
      matrix[x2][y2] = temporaryValue;
    }
  }


  public void printMatrix(){
    for(int row = 0; row < matrix.length; row++){
      for(int column = 0; column < matrix.length; column++){
        if (row == matrix.length-column-1){
          System.out.print(ANSI_YELLOW+ matrix[row][column] + ANSI_RESET + " ");
        }
        if(row != matrix.length-column-1){
          System.out.print(matrix[row][column] + " ");
        }
      }
        System.out.println();
    }
  }
  public void populateMatrix(){
    int startValue = 1;
    for(int row = 0; row < matrix.length; row++){
      for(int column = 0; column < matrix.length; column++){
        matrix[row][column] = startValue++;
      }
    }
  }

  public void flipMatrix(){
    for(int row = 0; row < matrix.length; row++){
      for(int column = 0; column < matrix.length/2; column++){
        /*if (row == column){
          continue;
        }*/
        swap(row, column, matrix.length-row-1, matrix.length-column-1);
      }
    }
  }
}
