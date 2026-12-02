
public class Matrix {
    private int[][] matrix;

    public Matrix(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException(
                "Matrix size must be positive."
            );
        }

        matrix = new int[size][size];

        System.out.println(
            "Created a " + size + " x " + size + " matrix."
        );
    }

    private void swap(int x1, int y1, int x2, int y2) {
        int temporary = matrix[x1][y1];

        matrix[x1][y1] = matrix[x2][y2];
        matrix[x2][y2] = temporary;
    }

    public void printMatrix() {
        String yellow = "\u001B[33m";
        String reset = "\u001B[0m";

        int size = matrix.length;
        int cellWidth = String.valueOf(size * size).length();

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {

                String value = String.format(
                    "%" + cellWidth + "d",
                    matrix[row][column]
                );

                if (row + column == size - 1) {
                    System.out.print(yellow + value + reset);
                } else {
                    System.out.print(value);
                }

                System.out.print("  ");
            }

            System.out.println();
        }
    }

    public void populateMatrix() {
        int value = 1;

        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0;
                 column < matrix[row].length; column++) {

                matrix[row][column] = value;
                value++;
            }
        }
    }

    public void flipMatrix() {
        int size = matrix.length;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {

                if (row + column < size - 1) {
                    swap(
                        row,
                        column,
                        size - 1 - column,
                        size - 1 - row
                    );
                }
            }
        }
    }
}
