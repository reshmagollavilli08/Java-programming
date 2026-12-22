import java.util.Scanner;

public class Area {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double r = sc.nextDouble();

        double area = Math.PI * r * r;

        System.out.printf("Area = %.2f%n", area);

        sc.close();
    }
}