import helpers.CLIColors;
import helpers.Print;

public class Matrix {
  private int[][] matrix;

  public Matrix(int size) {
    matrix = new int[size][size];
    Print.pln("\tYour matrix is " + size + " x " + size);
    Print.pln();
  }

  private void swap(int x1, int y1, int x2, int y2) {
    int temp = matrix[x1][y1];
    matrix[x1][y1] = matrix[x2][y2];
    matrix[x2][y2] = temp;
  }

  public void printMatrix() {
    int n = matrix.length;

    for (int row = 0; row < n; row++) {
      String line = "\t";
      for (int col = 0; col < n; col++) {
        if (row + col == n - 1) {
          Print.p(CLIColors.YELLOW + matrix[row][col] + CLIColors.NORMAL);
        } else {
          Print.p(matrix[row][col]);
        }

        if (col < n - 1) {
          Print.p ("\t");
        }
      }

      Print.pln();
    }

    Print.pln();
  }

  public void populateMatrix() {
    Print.p("\tPopulating matrix...");
    int n = matrix.length;
    int value = 1;
    for (int row = 0; row < n; row++) {
      for (int col = 0; col < n; col++) {
        matrix[row][col] = value++;
      }
    }
    Print.pln("matrix populated");
    Print.pln();
  }

  public void flipMatrix() {
    Print.p("\tFlipping matrix...");
    int n = matrix.length;
    for (int row = 0; row < n; row++) {
      for (int col = 0; col < n - 1 - row; col++) {
        swap(row, col, n - 1 - row, n - 1 - col);
      }
    }
    Print.pln("matrix flipped");
    Print.pln();
  }
}
