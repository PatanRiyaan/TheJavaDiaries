package Recursion.Practicals;


/**
Write a program to declare a square matrix M[][] of order ‘N’. Check if the matrix is a Doubly Markov matrix or not. A matrix which satisfies the following conditions is Doubly Markov Matrix:
(i) All elements are >= 0
(ii) Sum of each row = 1
(iii) Sum of each column = 1
Accept ‘N’ from the user where 3 <= N <= 9. Display an appropriate error message if ‘N’ is not in the given range or the entered numbers are negative. Allow the user to create a matrix and check whether the created matrix is a Doubly Markov Matrix or not.

Test your program for the following data and some random data:

Example 1
INPUT: N = 3
Enter elements in the matrix: 0.5, 0.25, 0.25, 0.25, 0.75, 0.0, 0.25, 0.0, 0.75
OUTPUT: FORMED MATRIX

0.5	0.25	0.25
0.25	0.75	0.0
0.25	0.0	0.75
IT IS A DOUBLY MARKOV MATRIX    
Example 2
INPUT: N = 3
Enter elements in the matrix: 1.5, 3, 0.15, 0.25, 4, 1.0, 0.25, 1.0, 3
OUTPUT: FORMED MATRIX

1.5	3	0.15
0.25	4	1.0
0.25	1.0	3
IT IS NOT A DOUBLY MARKOV MATRIX

Example 3
INPUT: N = 3
Enter elements in the matrix: 0.8, -4.0, 0.9, 3.5, 0.25, 0.25, 0.5, 0.0, 0.5
OUTPUT: NEGATIVE NUMBERS ENTERED. INVALID ENTRY
 */
public class DoublyMarkov
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class DoublyMarkov
     */
    public DoublyMarkov()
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