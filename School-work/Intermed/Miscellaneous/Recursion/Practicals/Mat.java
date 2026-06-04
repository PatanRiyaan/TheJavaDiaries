package Recursion.Practicals;


/**
Write a program to declare a matrix A[][] of order (M × N) where ‘M’ is the number of rows and ‘N’ is the number of columns such that both M and N must be greater than 2 and less than 20. Allow the user to input integers into this matrix.

Perform the following tasks on the matrix:
(a) Display the input matrix.
(b) Find the maximum and minimum value in the matrix and display them along with their position.
(c) Sort the elements of the matrix in descending order using standard sorting technique and rearrange them in the matrix.
(d) Output the rearranged matrix.
Test your program for the following data and some random data:

Example 1
INPUT:
M = 3
N = 4
ENTER ELEMENTS OF THE MATRIX:

 8 7 9  3
-2 0 4  5
 1 3 6 -4
OUTPUT:
ORIGINAL MATRIX

 8 7 9  3
-2 0 4  5
 1 3 6 -4
LARGEST NUMBER: 9
ROW = 0
COLUMN = 2
SMALLEST NUMBER = -4
ROW = 2
COLUMN = 3
REARRANGED MATRIX

-4 -2 0 1
 3  3 4 5
 6  7 8 9
Example 2
INPUT:
M = 3
N = 3
ENTER ELEMENTS OF THE MATRIX:

 7  9 3
-2  4 5
 1 16 4
OUTPUT:
ORIGINAL MATRIX

 7  9 3
-2  4 5
 1 16 4
LARGEST NUMBER: 16
ROW = 2
COLUMN = 1
SMALLEST NUMBER: -2
ROW = 1
COLUMN = 0
REARRANGED MATRIX

-2 1  3
 4 4  5
 7 9 16
Example 3
INPUT:
M = 3
N = 22
OUTPUT: SIZE OUT OF RANGE
 */
public class Mat
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class Mat
     */
    public Mat()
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