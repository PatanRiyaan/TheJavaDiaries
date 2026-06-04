package arrays.Sorted;
import java.util.Scanner;

class SpiralForm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value for the side: ");
        int z = sc.nextInt();

        int[][] a = new int[z][z];

        System.out.println("Enter " + (z * z) + " numbers:");
        for (int i = 0; i < z; i++) {
            for (int k = 0; k < z; k++) {
                a[i][k] = sc.nextInt();
            }
        }

        System.out.println("-----------------------------");
        System.out.println("YOUR SQUARE MATRIX");
        for (int i = 0; i < z; i++) {
            for (int k = 0; k < z; k++) {
                System.out.print(a[i][k] + " ");
            }
            System.out.println();
        }

        System.out.println("-----------------------------");
        System.out.println("In spiral form");

        int up = 0, down = z - 1, left = 0, right = z - 1;

        while (up <= down && left <= right) {
            // Traverse from left to right
            for (int i = left; i <= right; i++)
                System.out.print(a[up][i] + " ");
            up++;

            // Traverse from top to bottom
            for (int i = up; i <= down; i++)
                System.out.print(a[i][right] + " ");
            right--;

            // Traverse from right to left
            if (up <= down) {
                for (int i = right; i >= left; i--)
                    System.out.print(a[down][i] + " ");
                down--;
            }

            // Traverse from bottom to top
            if (left <= right) {
                for (int i = down; i >= up; i--)
                    System.out.print(a[i][left] + " ");
                left++;
            }
        }

        sc.close();
    }
}
