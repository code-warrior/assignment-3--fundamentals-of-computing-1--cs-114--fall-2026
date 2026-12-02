import java.util.Scanner;

public class Matrix {

    private int[][] matrix;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the size of your martix: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Please enter a positive integer.");
        }else{
            Matrix matrixObject = new Matrix(size);
        
            System.out.println("\nPrinting matrix with default values:");
            matrixObject.printMatrix();

            System.out.println("\nPopulated matrix:");
            matrixObject.populateMatrix();
            System.out.println("matrix populated");

            System.out.println("\nFlipped matrix:");
            matrixObject.flipMatrix();
            System.out.println("matrix flipped");

            System.out.println("\nPrinting flipped matrix:");
            matrixObject.printMatrix();
        }

    public Matrix(int size) {

        matrix = new int[size][size];

        System.out.println("Matrix dimensions: " + size + "x" + size);
    }

    private void swap(int x1, int y1, int x2, int y2) {

        int temp = matrix[x1][y1];

        matrix[x1][y1] = matrix[x2][y2];

        matrix[x2][y2] = temp;
    }

    public void printMatrix() {

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                if (row + col == matrix.length - 1) {

                    System.out.print("\u001B[33m");
                    System.out.print(matrix[row][col]);
                    System.out.print("\u001B[0m ");

                } else {
                    System.out.print(matrix[row][col] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public void populateMatrix() {

        int number = 1;

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                matrix[row][col] = number;

                number++;
            }
        }
    }

    public void flipMatrix() {

        int size = matrix.length;

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                if (row + col < size - 1) {

                    swap(row, col, size - 1 - col, size - 1 - row);
                }
            }
        }
    }
}
