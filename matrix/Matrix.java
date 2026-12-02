public class Matrix {
  private int[][] newArray;

  public Matrix(int size){
    newArray = new int[size][size];
  }

  private void swap(int x1, int y1, int x2, int y2){
    int temp = newArray[x1][y1];
    newArray[x1][y1] = newArray[x2][y2];
    newArray[x2][y2] = temp;
  }

  public void printMatrix(){
    for (int i = 0, j = 0; i < newArray.length; j++){
      if ((newArray.length - 1) == (i + j))
        System.out.print("\u001B[33m" + newArray[i][j] + "\t\u001B[0m");
      else
        System.out.print("\u001B[0m" + newArray[i][j] + "\t");

      if ((newArray.length - 1) == j){
        j = -1;
        i += 1;
        System.out.println();
      }
    }

    System.out.println();
  }

  public void populateMatrix(){
    int total = 0;

    for (int i = 0, j = 0; i < newArray.length; j++){
      total += 1;

      newArray[i][j] = total;

      if ((newArray.length - 1) == j){
        j = -1;
        i += 1;
      }
    }
  }

  public void flipMatrix(){
    int total = 0;

    for (int i = 0, j = 0; i < newArray.length; j++){
      total += 1;

      if ((((newArray.length * newArray.length)/2) >= total) && ((newArray.length - 1) != (i + j))){
        swap(i, j, (newArray.length - 1) - i, (newArray.length - 1) - j);
      }

      if ((newArray.length - 1) == j){
        j = -1;
        i += 1;
      }
    }
  }
}
