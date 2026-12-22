import java.util.*;

public class OperatorDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int a = sc.nextInt();

        System.out.println("Enter second number: ");
        int b = sc.nextInt();

        // Arithmetic Operators
        System.out.println("\n--- Arithmetic Operators ---");

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));

        if (b != 0) {
            System.out.println("a / b = " + (a / b));
            System.out.println("a % b = " + (a % b));
        } else {
            System.out.println("Division by zero is not possible");
        }

        // Relational Operators
        System.out.println("\n--- Relational Operators ---");

        System.out.println("a == b = " + (a == b));
        System.out.println("a != b = " + (a != b));
        System.out.println("a > b = " + (a > b));
        System.out.println("a < b = " + (a < b));
        System.out.println("a >= b = " + (a >= b));
        System.out.println("a <= b = " + (a <= b));

        // Logical Operators
        System.out.println("\n--- Logical Operators ---");

        System.out.println("(a>0)&&(b>0) = " + ((a > 0) && (b > 0)));
        System.out.println("(a<0)||(b>0) = " + ((a < 0) || (b > 0)));
        System.out.println("!(a>0) = " + (!(a > 0)));

        // Bitwise Operators
        System.out.println("\n--- Bitwise Operators ---");

        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("~a = " + (~a));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));

        sc.close();
    }
}
