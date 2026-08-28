
import java.util.Scanner;

public class JavaLoops {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please, enter height of the rectangle: ");
        int height = sc.nextInt();

        System.out.print("Please, enter width of the rectangle: ");
        int width = sc.nextInt();

        drawRectangle(height, width);
    }

    public static void drawRectangle(int height, int width) {
        for (int row = 0; row < height; row++) {
            // Top or bottom border: print full line of '*'
            if (row == 0 || row == height - 1) {
                for (int col = 0; col < width; col++) {
                    System.out.print("*");
                }
            } else {
                // Middle rows: print first '*', spaces, and last '*'
                System.out.print("*");
                for (int col = 0; col < width - 2; col++) {
                    System.out.print(" ");
                }
                // Only print closing '*' if width is greater than 1
                if (width > 1) {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
