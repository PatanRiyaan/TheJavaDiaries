package Recursion;
import java.util.Scanner;

class Emirp {

    int n;
    int rev;
    int f;

    // Constructor
    public Emirp(int nn) {
        n = nn;
        rev = 0;
        f = 2;
    }

    // Recursive function to check prime
    public int isprime(int x) {
        if (x < 2)
            return 0;
        if (x == f)
            return 1;
        if (x % f == 0)
            return 0;
        f++;
        return isprime(x);
    }

    // Method to check Emirp number
    public void isEmirp() {
        for (int i = n; i != 0; i /= 10)
            rev = rev * 10 + i % 10;

        if (isprime(n) == 1) {
            f = 2;
            if (isprime(rev) == 1)
                System.out.println("Emirp number!");
            else
                System.out.println("Not an Emirp number.");
        } else
            System.out.println("Not an Emirp number.");
    }

    // Main method
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = Integer.parseInt(in.nextLine());
        Emirp obj = new Emirp(num);
        obj.isEmirp();
    }
}
