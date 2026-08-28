
import java.util.Scanner;

public class HelloWorld {

  public static void main(String[] args) {
        int i = 20;
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter any word: ");
        String word = sc.next();
        System.out.println("You entered this word: " + word);

    System.out.println("Hello World");
    System.out.println(i / 3);

    System.out.println((double)i / 3);

    int x, y;
    y = 20;

    for (x = 0; x < 10; x++) {
      System.out.println("This is x: " + x);
      System.out.println("This is y: " + y);
      y = y -2;
    }
  }
}
