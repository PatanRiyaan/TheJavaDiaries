package Recursion;
import java.util.*;
/** e.g: i/p = 25, o/p = 19, i/p = 28, o/p = 1C
Class Name: DexiHex
Data Memebers
int num: stores the decimal num
String hexa: to store the hexa decimal equivalent 
Member methods:
DeciHex() :  default constructor
void getNum() : to accept the input
void convert(int n) : find the hexa decimal equivalent of the paramter n using recursion
void display() : dispays the input as well as the output by invoking the function 
 **/
public class DeciHex
{
    int num;
    String hexa;
    DeciHex(){ num = 0; hexa ="";}

    void getNum(){
        Scanner sc = new Scanner(System.in); 
        System.out.println("Please enter the decimal number: "); 
        num = sc.nextInt();
    }
    //Method 1
    void convert(int n){
        if(n!= 0){
            int d = n % 16;
            if(d <= 9) hexa = d + hexa;
            else if(d > 9) hexa = (char)(d + 55) + hexa;
            convert(n/16);
        }
    }
    //method 2
    void convert2(int n){
        if(n!= 0){
            hexa = "0123456789ABCDEF".charAt(n % 16) + hexa;
            convert2(n/16);
        }
    }
    void display(){
        System.out.println("The decimal Number: " + num);
        convert2(num);
        System.out.println("The Hexa Decimal Equivalent: " + hexa);
    }
}