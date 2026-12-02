import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a number");
        int size = scan.nextInt();

        if (size % 2 == 0) {
            printEvenDiamond(size);
        } else {
            printOddDiamond(size);
        }
    }

    private static void printOddDiamond(int size) {
        int middle = size / 2;

        for (int row = 0; row < size; row++) {
            int distance = Math.abs(middle - row);
            int stars = size - 2 * distance;

            for (int space = 0; space < distance; space++) {
                System.out.print(" ");
            }
            for (int star = 0; star < stars; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    private static void printEvenDiamond(int size) {
        int middle = size / 2;

        
        for (int row = 0; row <= size; row++) {
            int distance = Math.abs(middle - row);
            int stars = size - 2 * distance;

            if (stars < 1) {
                stars = 1;
            }

            int spaces = size + 1 - stars;
            for (int space = 0; space < spaces; space++) {
                System.out.print(" ");
            }
            for (int star = 0; star < stars; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
