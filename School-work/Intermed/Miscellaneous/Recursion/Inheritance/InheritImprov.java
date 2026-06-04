package Recursion.Inheritance;
import java.util.*;
/**
Question 10
A superclass Train has been defined to store the details of a train for booking tickets.
Define a subclass Booking to compute the total cost of the tickets based on the number of passengers and any discount for group bookings.
The details of the members of both the classes are given below:
Class name: Train
Data members/instance variables:
trainName : to store the name of the train
trainNumber : to store the train number
ticketPrice : to store the price of a single ticket in decimal
Methods/Member functions:
Train(…) : parameterized constructor to assign values to data members
void displayDetails() : to display the train details
Class name: Booking
Data members/instance variables:
numPassengers : to store the number of passengers for booking
groupDiscount : to store the group discount percentage
totalCost : to store the total cost after applying the group discount in decimal
Methods/Member functions:
Booking(…) : parameterized constructor to assign values to data members of both the classes
void calCost() : to calculate the cost as per the formula:
(ticketPrice × numPassengers), apply a group discount of 10% 
if numPassengers is greater than 5 and calculate the total cost with discount, if any
void displayDetails() : to display the train details, number of passengers, 
group discount and the total cost with discount, if any
Assume that the superclass Train has been defined.
Using the concept of Inheritance, specify the class Booking giving the details of the
constructor(…), void calCost() and void displayDetails()
The superclass, main function and algorithm need NOT be written.
 */
class Train
{
    String trainName, trainNumber;
    double ticketPrice;
    Train(String trainName, String trainNumber, double ticketPrice)
    {
        this.trainName = trainName;
        this.trainNumber = trainNumber;
        this.ticketPrice = ticketPrice;
    }

    void displayDetails()
    {
        System.out.println("Train Name: " + trainName);
        System.out.println("Train Number: " + trainNumber);
        System.out.println("Ticket Price: " + ticketPrice);
    }
}

class Booking extends Train
{
    int numPassengers;
    double groupDiscount, totalCost;
    Booking(String trainName, String trainNumber, double ticketPrice, int numPassengers)
    {
        super(trainName, trainNumber, ticketPrice);
        this.numPassengers = numPassengers;
        groupDiscount = totalCost = 0.0D;
    }

    void calCost()
    {
        groupDiscount = 0.1;
        totalCost = ticketPrice*numPassengers;
        totalCost -= (numPassengers > 5) ? groupDiscount*totalCost : 0;
    }

    void displayDetials()
    {
        super.displayDetails();
        System.out.println("Number of Passngers : " + numPassengers);
        System.out.println("Group Discount(%): " + ((numPassengers>5) ? groupDiscount*100 : 0));
        System.out.println("Total Cost, (with discount if any) : " + totalCost);
    }
}
public class InheritImprov
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the train: ");
        String trainName = sc.nextLine();
        System.out.println("Enter the Number of the train: ");
        String trainNumber = sc.nextLine();
        sc.nextLine();
        System.out.println("Enter the tikcet Price of the train: ");
        double ticketPrice = sc.nextDouble();
        System.out.println("Enter the number of passengers boarding: ");
        int numpassengers = sc.nextInt();
        Booking ob = new Booking(trainName, trainNumber, ticketPrice, numpassengers);
        ob.calCost(); ob.displayDetials();
    }
}
