package BounteousNature.PYQSCODE;
import java.util.*;
/**
Question 6
A class Perni has been defined to accept a positive integer in binary number system from
the user and display if it is a Pernicious number or not.
[A pernicious number is a binary number that has minimum of two digits and has prime
number of 1’s in it.]
Examples:
• 101 is a pernicious number as the number of 1’s in 101 = 2 and 2 is prime number.
• 10110 is a pernicious number as the number of 1’s in 10110 = 3 and 3 is prime
number.
• 1111 is a NOT a pernicious number as the number of 1’s in 1111 = 4 and 4 is NOT
a prime number.
The details of the members of the class are given below:
[10]
Class name : Perni
Data member/instance
variable:
num : to store a binary number
Methods / Member
functions:
Perni ( ) : constructor to initialise the data member
with 0
void accept( ) : to accept a binary number (containing 0’s and
1’s only)
int countOne(int k) : to count and return the number of 1’s in ‘k’
using recursive technique
void check ( ) : to check whether the given number is a
pernicious number by invoking the function
countOne( ) and to display an appropriate
message
Specify the class Perni giving the details of the constructor( ), void accept( ),int
countOne(int) and void check( ). Define a main( ) function to create an object and call the
functions accordingly to enable the task. 
 */
public class Perni
{
    int num;//stores binary
    Perni(){
        num = 0;
    }

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a binary number: ");
        num = sc.nextInt();
    }

    int countOne(int k){
        if(k == 0) return 0;
        return k%10 + countOne(k/10);
    }

    void check(){
        if(countOne(num) < 2){System.out.println("Not a Pernicious Number!"); return;}
        for(int i = 2; i <= Math.sqrt(countOne(num)); i++){
            if(countOne(num) % i == 0)
            {
                System.out.println("Not a Pernicious Number!"); 
                return;
            }
        }
        System.out.println("Pernicious Number");
    }
}