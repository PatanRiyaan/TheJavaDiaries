package BounteousNature.PYQSCODE;
import java.util.*;
/**
A superclass Flight has been defined to store the details of a flight. Define a subclass
Passenger to calculate the fare for a passenger.
The details of the members of both the classes are given below:
Class name : Flight
Data members/instance
variables:
flightno : to store the flight number in string
dep_time : to store the departure time in string
arr_time : to store the arrival time in string
basefare : to store the base fare in decimal
Methods/Member functions:
Flight(…) : parameterised constructor to assign values to
the data members
void show( ) : to display the flight details
Class name Passenger
Data members/instance
variables:
id : to store the ID of the passenger
name : to store the name of the passenger
tax : to store the tax to be paid in decimal
tot : to store the total amount to be paid in decimal
Methods/Member functions:
Passenger(…) : parameterised constructor to assign values to
the data members of both the classes
void cal( ) : to calculate the tax as 5% of base fare and total
amount(base fare + tax)
void show( ) : to display the flight details along with the
passenger details and total amount to be paid
Assume that the super class Flight has been defined. Using the concepts of Inheritance,
specify the class Passenger giving the details of constructor(…),void cal( ) and void show(
).
The super class, main function and algorithm need NOT be written.
   */
class Flight{
    String flightno, dept_time, arr_time; double basefare;
    Flight(String flightno, String dept_time, String arr_time, double basefare)
    {
        this.flightno = flightno;
        this.dept_time = dept_time;
        this.arr_time = arr_time;
        this.basefare = basefare;
    }
    void show(){
        System.out.println("Flight no: " + flightno);
        System.out.println("Depart T: " + dept_time);
        System.out.println("A T: " + arr_time);
        System.out.println("Base fare: " + basefare);
    }
}
class Passenger extends Flight{
    String id, name;
    double tax, tot;
    Passenger(String flightno, String dept_time, String arr_time, double basefare, String id, String name)
    {
        super(flightno, dept_time, arr_time, basefare);
        this.id = id; this.name = name;
        tax = tot = 0;
    }
    void cal(){
        tax = 0.05 * basefare;
        tot = basefare + tax;
    }
    void display(){
        super.show();
        System.out.println("ID " + id);
        System.out.println("Name: " + name);
        System.out.println("Tax: " + tax);
        System.out.println("Total: " + tot);
    }
}
public class Main
{

}