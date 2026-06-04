package Recursion.ObjectBase;
import java.util.*;
/**
A sports academy wants to conduct a freindly match between two teams with maximum fifteen players.
A class Spots contains three data members, to store the name of the team with 'n' number of players and their height of each.
Design a class Sports to compare the average height of both the teams.
Class Name: Sports
Data Members/Instance Variables
height[] : to store the height of each player.
name: to store the name of the team
n : to store the toatal number of players.
Members Methods: 
Sports(): Default constructor
Sports(int n, String name): to  initialize the number of players and name of the team
void fillHeight(): to enter the height of all the players
double averageHeight() : to calculate average height of the team.
String compare(Sports s1, Sports s2) : to compare average height of both the teams and return the name of players
-Expected this year for application-
Use: Number of data memebers can be reduced such that we do not need the number of objects times the datamemebers for 
The dot operator is used to access the referecnce of a object. Reuse the datamembers - polymorphism.
void display(String msg): to display the name of the team with the higher average height stored in msg. If both the teams have the same average height then msg should be "Both temas have the same average height"
 */
public class Sports {
    double[] height;
    String name;
    int n;

    Sports() {
        height = new double[15];
        name = "";
        n = 0;
    }

    Sports(int n, String name) {
        this(); // call default constructor
        this.n = n;
        this.name = name;
    }

    void fillHeight() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter heights for team: " + name);
        for (int i = 0; i < n; i++) {
            System.out.print("Height of player " + (i + 1) + ": ");
            height[i] = sc.nextDouble();
        }
    }

    double averageHeight() {
        return averageHeightHelper(0);
    }

    private double averageHeightHelper(int index) {
        if (index == n) return 0;
        return height[index] / n + averageHeightHelper(index + 1);
    }
    String compare(Sports s1, Sports s2) {
        double avg1 = s1.averageHeight();
        double avg2 = s2.averageHeight();
        if (Math.abs(avg1 - avg2) < 0.0001) {
            return "Both teams have the same average height";
        } else if (avg1 > avg2) {
            return s1.name + " has a higher average height.";
        } else {
            return s2.name + " has a higher average height.";
        }
    }
    void display(String msg) {
        System.out.println(msg);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxPlayers = 15;
        System.out.print("Enter number of players in each team (max 15): ");
        int nn = sc.nextInt();
        if (nn > maxPlayers || nn <= 0) {
            System.out.println("Invalid number of players.");
            return;
        }
        Sports ob = new Sports();
        Sports s1 = new Sports(nn, "SJBHS");
        Sports s2 = new Sports(nn, "SJPUC");
        s1.fillHeight();
        s2.fillHeight();
        ob.display(ob.compare(s1, s2));
    }
}
