public class Matrix {

    private int[][] matrix;

    public Matrix(int size) {
        matrix = new int[size][size];

        System.out.println("\nYour matrix is "
                + size + " x " + size);
    }

    private void swap(int x1, int y1, int x2, int y2) {
        int temporaryValue = matrix[y1][x1];

        matrix[y1][x1] = matrix[y2][x2];
        matrix[y2][x2] = temporaryValue;
    }

    public void printMatrix() {
        int size = matrix.length;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {

                if (row + column == size - 1) {
                    System.out.printf("\u001B[33m%-8d\u001B[0m",
                            matrix[row][column]);
                } else {
                    System.out.printf("%-8d",
                            matrix[row][column]);
                }
            }

            System.out.println();
        }
    }

    public void populateMatrix() {
        int currentValue = 1;

        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix.length; column++) {
                matrix[row][column] = currentValue;
                currentValue++;
            }
        }
    }

    public void flipMatrix() {
        int size = matrix.length;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size - row - 1; column++) {

                int oppositeRow = size - row - 1;
                int oppositeColumn = size - column - 1;

                swap(column, row, oppositeColumn, oppositeRow);
            }
        }
    }
}
