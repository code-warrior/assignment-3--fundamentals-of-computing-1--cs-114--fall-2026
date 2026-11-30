import helpers.CLIColors;
import helpers.Print;

public class Matrix {
  private int[][] matrix;

  public Matrix(int size) {
    matrix = new int[size][size];
    System.out.println("\tYour matrix is " + size + " x " + size);
    System.out.println();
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
          line += CLIColors.YELLOW + matrix[row][col] + CLIColors.NORMAL;
        } else {
          line += matrix[row][col];
        }

        if (col < n - 1) {
          line += "\t";
        }
      }

      Print.p(line);
    }

    Print.p();
  }

  public void populateMatrix() {
    System.out.print("\tPopulating matrix...");
    int n = matrix.length;
    int value = 1;
    for (int row = 0; row < n; row++) {
      for (int col = 0; col < n; col++) {
        matrix[row][col] = value++;
      }
    }
    System.out.println("matrix populated");
    System.out.println();
  }

  public void flipMatrix() {
    System.out.print("\tFlipping matrix...");
    int n = matrix.length;
    for (int row = 0; row < n; row++) {
      for (int col = 0; col < n - 1 - row; col++) {
        swap(row, col, n - 1 - row, n - 1 - col);
      }
    }
    System.out.println("matrix flipped");
    System.out.println();
  }
}
