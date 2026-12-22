import java.util.Scanner;

public class linear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[100];
        int n, key, pos = -1;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.print("\nEnter element to search: ");
        key = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at position: " + (pos + 1));
        }

        sc.close();
    }
}
