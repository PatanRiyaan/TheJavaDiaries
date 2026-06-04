package BounteousNature.PYQSCODE;
import java.util.*;
/**
A class Palprime has been defined to display Palprime words from a sentence. 
Palprime is a palindrome word and its length is a prime number.

Example:
Input:
MY MOM POSSESSES A GOOD LEVEL OF KNOWLEDGE IN MALAYALAM

Output:
MOM, LEVEL

The details of the members of the class are given below:

Class name : Palprime

Data member/instance variable:
line : to store a sentence

Methods/Member functions:

Palprime() :
constructor to initialise data member

void input() :
to accept the sentence in UPPER CASE

boolean isPalin(String n) :
to check whether the string n is a palindrome word and return true, 
otherwise return false

boolean primelen(String n) :
to find the length of the string and to check for prime and return true 
if the length is a prime number otherwise return false

void display() :
to display the palprime word(s) from the sentence by invoking 
isPalin() and primelen()

Specify the class Palprime giving details of the constructor(), void input(), 
boolean isPalin(String), boolean primelen(String) and void display(). 

Define the main() function to create an object and call the member functions 
accordingly to enable the task.
 */
public class Palprime
{
    String line;
    Palprime(){
        line  = "";
    }

    void input(){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter the sentence: ");
        line = sc.nextLine().toUpperCase().trim();
    }

    boolean isPalin(String n){
        String d = "";
        for(int i = 0; i < n.length(); i++)
            d += n.charAt(n.length() - 1 - i);
        return d.equals(n);
    }

    boolean primelen(String n){
        if(n.length() < 2) return false;//forgot this.
        for(int i = 2; i <= Math.sqrt(n.length()); i++){
            if(n.length() % i == 0)
                return false;//count++ means count must be zero for prime number
        }
        return true;
    }

    void display(){
        String dum = line.trim() +  " ";
        while(dum.length() > 0){
            int i = dum.indexOf(" ");
            String ext = dum.substring(0, i);
            if(isPalin(ext) && primelen(ext)){
                System.out.print(ext + ", ");
            }
            dum = dum.substring(i + 1);
        }
        System.out.println();
    }
    
    public static void main(){
        Palprime call = new Palprime();
        call.input();
        call.display();
    }
}