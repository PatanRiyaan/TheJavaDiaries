package Recursion;
import java.util.*;
/**
Design a class Spy to chek if the number is a spy number or not. A spy number is a number where the sum of its digits equal the product of the digits.
Example: 1124 => 1+1+2+4 = 8 and 1*1*2*4 = 8
Class Name: Spy
Data Members: num: to store th number
Member Methods: 
Spy(int nn): initialize the data memeber num = nn.
int sumOfDigits(int i) returns the sum of the digits of num using recursive technique
int prodOfDigits(int i): returns the product of num using recursion
void check() checks whether the given number is a spy number or not
 */
public class Spy
{
    int num;
    Spy(int nn){ num = nn; }

    int sumOfDigits(int i){
        if(i == 0){
            return 0;
        }
        return (i%10) + sumOfDigits(i/10);
    }

    int prodOfDigits(int i){
        if(i == 0)
            return 1;
        return (i%10) * prodOfDigits(i/10);
    }

    void check(){
        if(sumOfDigits(num) == prodOfDigits(num))
            System.out.println("A spy Number");
        else System.out.println("Not a spy number!");
    }
}
