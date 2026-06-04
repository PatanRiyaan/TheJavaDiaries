package Recursion.Practicals;


/**
Write a program to accept a sentence which may be terminated by either ‘.’, ‘?’ or ‘!’ only. The words may be separated by a single blank space and should be case-sensitive.

Perform the following tasks:
(a) Determine if the accepted sentence is a Pangram or not. A Pangram is a sentence that contains every letter of the alphabet at least once. Example: “The quick brown fox jumps over the lazy dog.”
(b) Display the first occurring longest and shortest word in the accepted sentence.
Example 1
INPUT: Pack my box with five dozen liquor jugs.
OUTPUT:
IT IS A PANGRAM
LONGEST WORD: liquor
SHORTEST WORD: my

Example 2
INPUT: THE QUICK BROWN FOX JUMPS OVER THE LAZY DOG.
OUTPUT:
IT IS A PANGRAM
LONGEST WORD: QUICK
SHORTEST WORD: THE

Example 3
INPUT: Hello my World.
OUTPUT:
IT IS NOT A PANGRAM
LONGEST WORD: Hello
SHORTEST WORD: my
Example 4
INPUT: Alas! it failed#
OUTPUT: INVALID INPUT
 */
public class Pangram
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class Pangram
     */
    public Pangram()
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