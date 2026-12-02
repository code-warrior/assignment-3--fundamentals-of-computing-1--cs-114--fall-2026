import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a integer: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Please enter an integer.");
        } else {

            for (int i = 1; i <= size; i++) {

                for (int j = 0; j < size - i; j++) {
                    System.out.print(" ");
                }

                for (int j = 0; j < i; j++) {
                    System.out.print("* ");
                }

                System.out.println();
            }

            for (int i = size - 1; i >= 1; i--) {

                for (int j = 0; j < size - i; j++) {
                    System.out.print(" ");
                }

                for (int j = 0; j < i; j++) {
                    System.out.print("* ");
                }

                System.out.println();
            }
        }

        input.close();
    }
}
