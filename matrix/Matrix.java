public class Matrix {
    private int[][] matrix;

    public Matrix(int size) {
        matrix = new int[size][size];
        System.out.println("Matrix dimensions: " + size + " x " + size);
    }

    private void swap(int x1, int y1, int x2, int y2) {
        int temp = matrix[x1][y1];
        matrix[x1][y1] = matrix[x2][y2];
        matrix[x2][y2] = temp;
    }

    public void printMatrix() {
        int n = matrix.length;
        int width = String.valueOf(n * n).length() + 1;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                String cell = String.format("%" + width + "d", matrix[row][col]);
                if (row + col == n - 1) {
                    // Top-right to bottom-left diagonal in yellow
                    System.out.print("\u001B[33m" + cell + "\u001B[0m");
                } else {
                    System.out.print(cell);
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public void populateMatrix() {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                matrix[row][col] = 1 + (row * n + col);
            }
        }
    }

    public void flipMatrix() {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                // Only the cells above the diagonal; each swaps with its mirror
                // across the diagonal. Diagonal cells (row + col == n - 1) are untouched.
                if (row + col < n - 1) {
                    swap(row, col, n - 1 - col, n - 1 - row);
                }
            }
        }
    }
}
