package Recursion.Inheritance;
import java.util.*;
/**
Define a super class Student and two sub-classes TestMarks and Result along with an interface class schoolRecord with the given data
Class Name: Student
Data Members: 
indexNo: integer to store index number
Memeber function
void getIndexNumber(int rn): to assign indexNo. = rn as the index number
void show() : to print the index number
Class name : TestMarks
sub1, sub2  : double type variables to store marks in the two subjects.
Member functions:
void readMarks(double s1, double s2) : to assign sub1 = s1 and sub2 = s2 as marks in the two subjects
void showMarks() : to print the marks in two subjects
Interface Nmae: schoolRecord
Data Members:
dob : to asign the date of birth to this variable
Member Functions:
void printDOB() :to decalre function printDOB()
Class Name: Result
Data Members : 
total : double type variable to store total marks
Member functions: 
void printDOB : to define the interface class function to print the date of birth.
void Display() : to find the total marks and by invoking suitable funtions print hte index number marks in two subjects date of birth and total marks

(d) Specify the class result by extending class TestMarks, and implementing schoolRecord. Also define the main functuion to define and call other functions
 */

class Student {
    int indexNo;
    void getIndexNumber(int rn) {
        indexNo = rn;
    }
    void show() {
        System.out.println("Index Number: " + indexNo);
    }
}

class TestMarks extends Student {
    double sub1, sub2;
    void readMarks(double s1, double s2) {
        sub1 = s1;
        sub2 = s2;
    }
    void showMarks() {
        System.out.println("Marks in Subject One: " + sub1);
        System.out.println("Marks in Subject Two: " + sub2);
    }
}

interface schoolRecord {
    static String dob = "10-08-2008";
    abstract void printDOB();
}

class Result extends TestMarks implements schoolRecord {
    double total;
    public void printDOB() {
        System.out.println("Date of Birth: " + dob);
    }
    void Display() {
        total = sub1 + sub2;
        show();
        showMarks();
        printDOB();
        System.out.println("Total Marks: " + total);
    }
}

public class SampleProg9 {
    public static void main(String[] args) {
        Result r = new Result();
        r.getIndexNumber(101);
        r.readMarks(85.5, 92.0);
        r.Display();
    }
}
