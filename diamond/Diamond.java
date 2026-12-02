import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter a number");

        if (!scanner.hasNextInt()) {
            System.out.println("please enter a valid integer.");
            return;
        }

        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("please enter a positive integer.");
            return;
        }

        if (size % 2 == 0) {
            printEvenDiamond(size);
        } else {
            printOddDiamond(size);
        }
    }

    private static void printOddDiamond(int size) {
        int middleRow = size / 2;

        for (int row = 0; row < size; row++) {
            int spaces = Math.abs(middleRow - row);
            int stars = size - (2 * spaces);

            for (int column = 0; column < spaces; column++) {
                System.out.print(" ");
            }

            for (int column = 0; column < stars; column++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    private static void printEvenDiamond(int size) {
        for (int row = 0; row <= size; row++) {
            int distanceFromEnd = Math.min(row, size - row);
            int stars = (distanceFromEnd == 0)
                    ? 1 : 2 * distanceFromEnd;

            int spaces = size + 1 - stars;

            for (int column = 0; column < spaces; column++) {
                System.out.print(" ");
            }

            for (int column = 0; column < stars; column++) {
                if (column > 0) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }
    }
}
