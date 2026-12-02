// import java.util.Scanner;

public class Matrix {

    private int[][] matrixArray;

    public Matrix(int size) {
        matrixArray = new int[size][size];
        System.out.println("Created a " + size + " x " + size + " matrix.");
    }

    private void swap(int x1, int y1, int x2, int y2) {
        int tempararyStorage = matrixArray[x1][y1];
        matrixArray[x1][y1] = matrixArray[x2][y2];
        matrixArray[x2][y2] = tempararyStorage; 
    }

    public void fillMatrixArray() {
        int value = 1;

        for (int row = 0; row < matrixArray.length; row++) {
            for (int collum = 0; collum < matrixArray[row].length; collum++) {
                matrixArray[row][collum] = value++;
            }
        }
    }

    public void printMatrixArray() {
        for (int row = 0; row < matrixArray.length; row++) {
            for (int collum = 0; collum < matrixArray[row].length; collum++) {
                System.out.print(matrixArray[row][collum] + " ");
            }
            System.out.println();
        }
    }

    public void flipMatrixNumbers() {
        int n = matrixArray.length;

        for (int collum = 0; collum < n; collum++) {
            for (int row = 0; row < n - collum - 1; row++) {

                int oppisetRow = n - 1 - row;
                int oppisetCol = n - 1 - collum;

                swap(row, collum, oppisetRow, oppisetCol);
            }
        }
    }

}
