public class Matrix {
private static final String yellowText = "\u001B[33m";
    private static final String resetColor = "\u001B[0m";

    private int[][] matrix;

    public Matrix(int size) {
        matrix = new int[size][size];

        System.out.println("\n\tYour matrix is " + size + " \u00D7 " + size);
    }

    private void swap(int x1, int y1, int x2, int y2) {
        int temporaryValue = matrix[x1][y1];

        matrix[x1][y1] = matrix[x2][y2];
        matrix[x2][y2] = temporaryValue;
    }

    public void printMatrix() {
        int size = matrix.length;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (row + column == size - 1) {
                    System.out.print("\t" + yellowText + matrix[row][column] + resetColor);
                } else {
                    System.out.print("\t" + matrix[row][column]);
                }
            }

            System.out.println();
        }
    }

    public void populateMatrix() {
        int size = matrix.length;
        int nextValue = 1;

        System.out.print("\n\tPopulating matrix...");

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                matrix[row][column] = nextValue;
                nextValue++;
            }
        }

        System.out.println("matrix populated");
    }

    public void flipMatrix() {
        int size = matrix.length;

        System.out.print("\n\tFlipping matrix...");

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size - 1 - row; column++) {
                swap(row, column, size - 1 - row, size - 1 - column);
            }
        }

        System.out.println("matrix flipped");
    }
}
    