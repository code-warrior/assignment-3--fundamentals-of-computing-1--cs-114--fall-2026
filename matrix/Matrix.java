public class Matrix {
    int [][] matrix;
    String yellow = "\033[33m\033[1m";
    String normal = "\033[0m";

    public Matrix(int size){
        matrix = new int[size][size];
        System.out.println("Your entered matrix is a " + size + " by " + size + " matrix.");

    }

    private void swap(int x1, int y1, int x2, int y2){
        int swapOne = matrix[x1][y1];
        int swapTwo = matrix[x2][y2];

        matrix[x1][y1] = swapTwo;
        matrix[x2][y2] = swapOne;

    }

    public void printMatrix(){
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix.length; j++){
                if ((i + j) == (matrix.length - 1)){
                    System.out.print(yellow + matrix[i][j] + "\t" + normal);
                }

                else{
                    System.out.print(matrix[i][j] + "\t"); 
                }

            }
            System.out.println();
        }

    }

    public void populateMatrix(){
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix.length; j++){
                matrix[i][j] = j + (matrix.length * i) + 1;

            }
        
        }

    }

    public void flipMatrix(){
        for (int i = 0; i < (matrix.length - 1); i++){
            for (int j = 0; j < (matrix.length - (i + 1)); j++){
                if((i + j) != (matrix.length - 1)){
                    int swapX = matrix.length - (i + 1);
                    int swapY = matrix.length - (j + 1);

                    swap(i, j, swapX, swapY);
                }
            }
        
        }

    }

}
