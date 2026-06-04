package BounteousNature.PYQSCODE;
import java.util.*;
/**
 * Write a description of class Main2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class Hotel{
    String roomNo, type; double rate;
    Hotel(String rn, String t, double r){
        roomNo = rn; type = t; rate = r;
    }
    void show(){
        System.out.println("Room Number: " + roomNo);
        System.out.println("Type: " + type);
        System.out.println("Rate: " + rate);
    }
}
class Guest extends Hotel{
    int gid, days;
    double total, serviceCharge;
    String gname;
    Guest(String r, String t, double rate, int gid, int days, String gname){
        super(r,t,rate);
        this.gid = gid;
        this.days = days;
        this.gname = gname;
        total = serviceCharge = 0.0D;
    }
    void calc(){
        serviceCharge = 0.1 * rate * days;
        total = rate*days + serviceCharge;
    }
    void show(){
        super.show();
        System.out.println("Guest Name: " + gname);
        System.out.println("Guest ID Number: " + gid);
        System.out.println("Number of Days stayed: " + days);
        System.out.println("Service Charge: " + serviceCharge);
        System.out.println("Total Amount: " + total);
    }
}
public class Main2
{
}