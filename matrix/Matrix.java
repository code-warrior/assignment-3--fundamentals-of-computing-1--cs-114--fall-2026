import helpers.Print;
import helpers.CLIColors;

public class Matrix {
  private int[][] matrix;

  public Matrix(int size) {
    matrix = new int[size][size];
    Print.p("Matrix dimensions: " + size + " x " + size);
  }

  public void printMatrix() {
    int lastIndex = matrix.length - 1;

    for (int row = 0; row < matrix.length; row++){
      for (int col = 0; col < matrix[row].length; col++){
        if (col > 0) {
          System.out.print("\t");
        }

        if (row + col == lastIndex) {
          System.out.print(CLIColors.YELLOW + matrix[row][col] + CLIColors.RESET);
        } else {
          System.out.print(matrix[row][col]);
        }
      }

      Print.p();
    }
  }

  public void populateMatrix() {
    int number = 1;

    for (int row = 0; row < matrix.length; row++) {
      for (int col = 0; col < matrix[row].length; col++){
        matrix[row][col] = number;
        number++;
      }
    }
  }

  private void swap(int x1, int y1, int x2, int y2) {
    int temp = matrix[y1][x1];
    matrix[y1][x1] = matrix[y2][x2];
    matrix[y2][x2] = temp;
  }

  public void flipMatrix() {
    int lastIndex = matrix.length - 1;

    for (int row = 0; row < matrix.length; row++){
      int diagonalCol = lastIndex - row;

      for (int col = 0; col < diagonalCol; col++){
        int otherRow = lastIndex - row;
        int otherCol = lastIndex - col;

        swap(col, row, otherCol, otherRow);
      }
    }
  }
}
