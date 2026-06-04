package arrays.Sorted;

import java.util.*;

public class DDAQuestion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of the row: ");
        int r = sc.nextInt();

        char[][] a = new char[r][r];

        System.out.println("Enter three characters:");
        System.out.print("Enter First character: ");
        char c1 = sc.next().charAt(0);
        System.out.print("Enter Second character: ");
        char c2 = sc.next().charAt(0);
        System.out.print("Enter Third character: ");
        char c3 = sc.next().charAt(0);

        // Filling matrix according to the pattern
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {

                if (i == j || (i + j) == r - 1) {
                    a[i][j] = c3; // Diagonals
                } else if ((i < j && i + j < r - 1) || (i > j && i + j > r - 1)) {
                    a[i][j] = c1; // Upper and lower intersections
                } else {
                    a[i][j] = c2; // Left and right intersections
                }
            }
        }

        // Display the matrix
        System.out.println("\nThe Matrix is:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
