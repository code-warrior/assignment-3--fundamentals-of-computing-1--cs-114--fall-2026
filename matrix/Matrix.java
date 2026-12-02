public class Matrix {
  private int[][] matrix;

  public Matrix(int size) {
    matrix = new int[size][size];

    System.out.println("\n\tYour matrix is " + size + " x " + size);
  }

  private void swap(int x1, int y1, int x2, int y2) {
    int temporary = matrix[x1][y1];

    matrix[x1][y1] = matrix[x2][y2];
    matrix[x2][y2] = temporary;
  }

  /*
   * A cell sits on the diagonal running from top right to bottom left when
   * its row and column indices add up to the last index of the matrix.
   */
  public void printMatrix() {
    int lastIndex = matrix.length - 1;

    for (int row = 0; row < matrix.length; row++) {
      for (int column = 0; column < matrix.length; column++) {
        if (row + column == lastIndex) {
          System.out.print("\t\u001B[33m" + matrix[row][column] + "\u001B[0m");
        } else {
          System.out.print("\t" + matrix[row][column]);
        }
      }

      System.out.println();
    }
  }

  public void populateMatrix() {
    int value = 1;

    for (int row = 0; row < matrix.length; row++) {
      for (int column = 0; column < matrix.length; column++) {
        matrix[row][column] = value;
        value++;
      }
    }
  }

  /*
   * Every cell above the diagonal trades places with its mirror image on the
   * other side of the matrix. The cells on the diagonal are never visited.
   */
  public void flipMatrix() {
    int lastIndex = matrix.length - 1;

    for (int row = 0; row < lastIndex; row++) {
      for (int column = 0; column < lastIndex - row; column++) {
        swap(row, column, lastIndex - row, lastIndex - column);
      }
    }
  }
}
