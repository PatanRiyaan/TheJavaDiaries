package Recursion.Random;
import java.util.Scanner;
class Record {
    protected String name[];
    protected int rnk[];
    public Record() {
        name = new String[50];
        rnk = new int[50];
    }
    public void readValues() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter names and ranks of 50 students:");
        for (int i = 0; i < 50; i++) {
            System.out.print("Name " + (i + 1) + ": ");
            name[i] = in.nextLine();
            System.out.print("Rank: ");
            rnk[i] = Integer.parseInt(in.nextLine());
        }
    }
    public void display() {
        System.out.println("\nName and Rank List:");
        for (int i = 0; i < 50; i++) {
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
        for (int i = 1; i < 50; i++) {
            if (rnk[i] < rnk[index]) {
                index = i;   // smaller rank number = higher rank
            }
        }
    }
    public void display() {
        super.display();
        System.out.println("\nStudent with the Topmost Rank:");
        System.out.println(name[index] + " - Rank " + rnk[index]);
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
