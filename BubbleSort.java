import java.util.*;

public class BubbleSort {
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

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (ar[j] > ar[j + 1]) {
                    int temp = ar[j];
                    ar[j] = ar[j + 1];
                    ar[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Array:");

        for (int x : ar) {
            System.out.print(x + " ");
        }

        sc.close();
    }
}