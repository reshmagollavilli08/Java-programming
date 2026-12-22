
import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x number: ");
        int x = sc.nextInt();

        System.out.print("Enter y number: ");
        int y = sc.nextInt();

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("x = " + x + "  y = " + y);

        sc.close();
    }
}