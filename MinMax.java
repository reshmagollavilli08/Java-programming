import java.util.*;

public class MinMax {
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

        int min = ar[0];
        int max = ar[0];

        for (int x : ar) {
            if (x < min) {
                min = x;
            }

            if (x > max) {
                max = x;
            }
        }

        System.out.println("Min = " + min);
        System.out.println("Max = " + max);

        sc.close();
    }
}