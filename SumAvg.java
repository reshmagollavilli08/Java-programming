import java.util.*;

public class SumAvg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many? ");
        int n = sc.nextInt();

        int[] ar = new int[n];

        System.out.println("Enter " + n + " values:");

        for (int i = 0; i < n; i++) {
            System.out.print("ar[" + i + "] = ");
            ar[i] = sc.nextInt();
        }

        int sum = 0;

        for (int x : ar) {
            sum += x;
        }

        double avg = (double) sum / n;

        System.out.println("Sum = " + sum);
        System.out.println("Avg = " + avg);

        sc.close();
    }
}