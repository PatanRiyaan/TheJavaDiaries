package Recursion.Practicals.PYQ;
import java.util.*;
/**
A superclass Train has been defined to store train details for ticket booking.
A subclass Booking computes the total cost of tickets based on:
Number of passengers
Group discount (if applicable)
Class name: Train
Data members:
trainName: name of the train
trainNumber: train number
ticketPrice: price of a single ticket (decimal)
Methods:
Train(...): parameterized constructor to assign values
void displayDetails(): to display train details

Class name: Booking (inherits from Train)
Data members:
numPassengers: number of passengers
groupDiscount: discount percentage
totalCost: total cost after applying discount (decimal)
Methods:
Booking(...): parameterized constructor
void calCost(): calculates cost using formula:ticketPrice * numPassengers, then applies discount 10% if numPassengers > 5
void displayDetails(): displays train details, number of passengers, discount, and total cost
Note:Assume superclass Train is defined.Only specify subclass Booking with constructor, calCost(), and displayDetails(). 
*/
class Train{
    String trainName, trainNumber; double ticketPrice;
    Train(String trainName, String trainNumber, double ticketPrice){
        this.trainName = trainName;
        this.trainNumber = trainNumber;
        this.ticketPrice = ticketPrice;
    }
    void displayDetails(){
        System.out.println("Train Name: " + trainName);
        System.out.println("Train Number: " + trainNumber);
        System.out.println("Ticket Price: " + ticketPrice);
    }
}

class Booking extends Train{
    int numPassengers; double groupDiscount, totalCost;
    Booking(String trainName, String trainNumber, double ticketPrice, int numPassengers){
        // super.trainName = trainName;
        // super.trainNumber = trainNumber;
        // super.ticketPrice = ticketPrice;
        // this is wrong
        
        //correct approach
        super(trainName, trainNumber, ticketPrice);
        this.numPassengers = numPassengers; totalCost = groupDiscount = 0;
    }
    void calCost(){
        totalCost = ticketPrice * numPassengers;
        if(numPassengers > 5) { groupDiscount = 0.1; totalCost -= 0.1*totalCost;}
    }
    void displayDetails(){
        super.displayDetails();
        System.out.println("Number of Passengers: " + numPassengers);
        System.out.println("Group Discount: " + (groupDiscount*100) + "%");
        System.out.println("Total Cost: " + totalCost);
    }
}
public class InheritanceIE
{
    public static void main(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter the details: ");
    System.out.println("Please enter the train name: ");
    String t = sc.nextLine();
    System.out.println("Please enter the train number: ");
    String tn = sc.nextLine();
    System.out.println("Please enter the ticket price: ");
    double tp = sc.nextDouble();
    
    System.out.println("Enter the number of Passengers: ");
    int num = sc.nextInt();
    Booking ob = new Booking(t, tn, tp, num);
    ob.calCost();
    ob.displayDetails();
}
}