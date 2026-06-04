package Recursion.Random;

import java.util.Scanner;

class Equilibrium {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("L = ");
        int L = in.nextInt();

        // Validate array size
        if (L < 3 || L > 50) {
            System.out.println("INVALID INPUT");
            return;
        }

        int A[] = new int[L];
        System.out.println("Enter array elements:");
        for (int i = 0; i < L; i++) {
            A[i] = in.nextInt();
        }

        // Display the array
        System.out.print("Array: ");
        for (int i = 0; i < L; i++) {
            System.out.print(A[i]);
            if (i < L - 1)
                System.out.print(", ");
        }
        System.out.println();

        // Find equilibrium indices
        boolean found = false;
        System.out.print("Equilibrium Indices: ");
        for (int i = 0; i < L; i++) {
            int leftSum = 0, rightSum = 0;

            for (int j = 0; j < i; j++)
                leftSum += A[j];

            for (int j = i + 1; j < L; j++)
                rightSum += A[j];

            if (leftSum == rightSum) {
                if (found)
                    System.out.print(", ");
                System.out.print(i);
                found = true;
            }
        }

        if (!found)
            System.out.print("NIL");

        System.out.println();
    }
}