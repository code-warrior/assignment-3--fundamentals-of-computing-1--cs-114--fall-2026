public class Matrix {

  private int[][] matrix;

  public Matrix(int size) {
   matrix = new int[size][size];
  }

  public void populateMatrix() {
    int value = 1;

    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix.length; j++) {
        matrix[i][j] = value;
        value++;
      }
    }
  }

  public void printMatrix() {
    int size = matrix.length;

    for (int row = 0; row < size; row++) {
      for (int col = 0; col < size; col++) {

        if (row + col == size - 1) {
          System.out.print("\u001B[33m" + matrix[row][col] + "\u001B[0m\t");
        } else {
          System.out.print(matrix[row][col] + "\t");
        }
      }
      System.out.println();
    }
  }

  public void flipAcrossDiagonal() {
    int size = matrix.length;

    for (int row = 0; row < size; row++) {
      for (int col = 0; col < size - row - 1; col++) {
        int temp = matrix[row][col];
        matrix[row][col] = matrix[size - 1 - row][size - 1 - col];
        matrix[size - 1 - row][size - 1 - col] = temp;
      }
    }
  }
}
