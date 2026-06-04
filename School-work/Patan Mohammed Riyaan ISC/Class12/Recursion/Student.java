package Recursion;

import java.util.Scanner;

class Record {
    protected String name[];
    protected int rnk[];

    public Record() {
        name = new String[5];  // Set to 50 if needed
        rnk = new int[5];
    }

    public void readValues() {
        Scanner in = new Scanner(System.in);
        for (int i = 0; i < name.length; i++) {
            System.out.print("Name " + (i + 1) + ": ");
            name[i] = in.nextLine();

            System.out.print("Rank: ");
            rnk[i] = Integer.parseInt(in.nextLine());
        }
    }

    public void display() {
        System.out.println("\nList of Students and Ranks:");
        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i] + " - " + rnk[i]);
        }
    }
}

class Rank extends Record {
    int index;

    public Rank() {
        super();
        index = 0;
    }

    public void highest() {
        for (int i = 1; i < name.length; i++) {
            if (rnk[i] < rnk[index]) {
                index = i;
            }
        }
    }

    public void display() {
        super.display();
        System.out.println("\nTopmost Rank Holder:");
        System.out.println(name[index] + " with Rank " + rnk[index]);
    }
}

public class Student {
    public static void main(String[] args) {
        Rank obj = new Rank();
        obj.readValues();
        obj.highest();
        obj.display();
    }
}
