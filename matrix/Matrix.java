public class Matrix {

  int matrix [][];

  public Matrix(int size){
    this.matrix = new int[size][size];
    System.out.println(""+ "Your matrix is a " + size + " by "+ size + " matrix.");
  }

  private void swap( int x1, int y1, int x2, int y2 ){
    int temp = matrix[x1][y1];
    matrix[x1][y1] = matrix[x2][y2];
    matrix[x2][y2] = temp;
  }

  public void printMatrix(){
    System.out.println("Printing matrix with default values...");
    for(int i = 0; i < matrix.length; i++){
      for(int j = 0; j < matrix.length; j++){
        if(i+j==matrix.length-1){
          System.out.print(""+"["+"\u001B[33m"+"0"+"\u001B[0m"+"]");
        }else{
          System.out.print(""+"[0]");
        }
      }
      System.out.println();
    }
  }
  public void populateMatrix(){
    int value = 1;
    System.out.println("Populating Matrix...");
    for (int i = 0; i < matrix.length; i++){
      for(int j = 0; j < matrix.length; j++){
        matrix[i][j] = value;
        value++;
      }
    }
      for(int k = 0; k< matrix.length; k++){
        for(int z = 0; z< matrix.length; z++){
          if(k+z==matrix.length-1){
          System.out.print(""+"["+"\u001B[33m"+matrix[k][z]+"\u001B[0m"+"]");
        }else{
          System.out.print("["+matrix[k][z]+"]");
        }
      }
      System.out.println();
        }
      }

      public void flipMatrix(){
        for(int i = 0; i < matrix.length; i++){
          for(int j = 0; j < matrix[i].length; j++){
            if(i + j < matrix.length - 1){
              swap(i, j, matrix.length - 1 - i, matrix.length - 1 - j);
            }
          }
        }

        System.out.println("Printing flipped matrix...");
        for(int i = 0; i < matrix.length; i++){
          for(int j = 0; j < matrix[i].length; j++){
            if(i + j == matrix.length - 1){
              System.out.print("[" + "\u001B[33m" + matrix[i][j] + "\u001B[0m" + "]");
            }else{
              System.out.print("[" + matrix[i][j] + "]");
            }
          }
          System.out.println();
        }
      }


}
