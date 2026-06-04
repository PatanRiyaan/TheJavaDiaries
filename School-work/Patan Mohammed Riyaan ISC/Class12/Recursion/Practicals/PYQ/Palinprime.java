package Recursion.Practicals.PYQ;


/**
A class Palprime has been defined to display Palprime words of a sentence.A Palprime is a word that is:
A palindrome
And has a length that is a prime number
Example:Input: MY MOM POSSESSES A GOOD LEVEL OF KNOWLEDGE IN MALAYALAM Output: MOM, LEVEL
Class name: Palprime
Data member/instance variable:
line: to store a sentence
Methods/Member functions:
Palprime(): constructor to initialise data members
void accept(): to accept the sentence in UPPER CASE
boolean isPalin(String n): to check whether the string n is a palindrome
boolean primelem(String n): to check if the length of n is a prime number
void display(): to display the Palprime words by invoking isPalin() and primelem()
Task:Specify the class Palprime with all methods and constructor.
Define a main() function to create an object and call the member functions accordingly. */
public class Palinprime
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class Palinprime
     */
    public Palinprime()
    {
        // initialise instance variables
        x = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }
}