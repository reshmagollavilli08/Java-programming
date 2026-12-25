import java.util.*;

public class RemoveDuplicates {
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

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (ar[i] == ar[j]) {
                    for (int k = j; k < n - 1; k++) {
                        ar[k] = ar[k + 1];
                    }
                    n--;
                    j--;
                }
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < n; i++) {
            System.out.print(ar[i] + " ");
        }

        sc.close();
    }
}