package Recursion.Inheritance;
import java.util.*;
class Flight//do not write public in such cases unless it is a new class in its seperate new class file
{
    String flightno, dep_time, arr_time;
    double basefare;
    Flight(String flightno,String dep_time, String arr_time, double basefare)
    {
        this.flightno = flightno;
        this.dep_time = dep_time;
        this.arr_time = arr_time;
        this.basefare = basefare;
    }

    void show()
    {
        System.out.println("Flight Number: " + flightno);
        System.out.println("Departure Time: " + dep_time);
        System.out.println("Arrival Time: " + arr_time);
        System.out.println("Base Fare: " + basefare);
    }
}
class Passenger extends Flight
{
    String id, name;
    double tax, tot;
    Passenger(String flightno,String dep_time, String arr_time, double basefare, String id, String name)
    {
        super(flightno, dep_time, arr_time, basefare);
        this.id = id;
        this.name = name;
        this.tax = 0;
        this.tot = 0;
    }

    void cal()
    {
        tax = 0.5 * basefare;
        tot = basefare + tax;
    }

    void show()
    {
        super.show();
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Tax : " + tax);
        System.out.println("Total Amount: " + tot);
    }
}
public class Inherit2025
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Flight number: ");
        String flightno = sc.nextLine();
        // sc.nextLine();
        System.out.println("Enter the Departure Time: ");
        String dep_time = sc.nextLine();
        
        System.out.println("Enter the Arrival Time: ");
        String arr_time = sc.nextLine();
        System.out.println("Enter the ID: ");
        String id = sc.nextLine();
        System.out.println("Enter the Name: ");
        String name = sc.nextLine();
        // sc.nextLine();
        System.out.println("Enter the Base Fare: ");
        double basefare = sc.nextDouble();
        
        Passenger ob = new Passenger(flightno, dep_time, arr_time, basefare, id, name);
        ob.cal();
        ob.show();
    }
}

