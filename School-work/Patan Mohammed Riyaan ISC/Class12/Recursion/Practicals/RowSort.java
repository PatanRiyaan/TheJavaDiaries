package Recursion.Practicals;


/**
Question 2
Write a program to declare a matrix a[][] of order (m × n) where 'm' is the number of rows and 'n' is the number of columns such that the values of both 'm' and 'n' must be greater than 2 and less than 10. Allow the user to input integers into this matrix. Perform the following tasks on the matrix:

Display the original matrix.
Sort each row of the matrix in ascending order using any standard sorting technique.
Display the changed matrix after sorting each row.
Test your program for the following data and some random data:

Example 1

INPUT:
M = 4
N = 3

ENTER ELEMENTS OF MATRIX:

OUTPUT:
ORIGINAL MATRIX


MATRIX AFTER SORTING ROWS

Example 2

INPUT:
M = 3
N = 3

ENTER ELEMENTS OF MATRIX

OUTPUT:
ORIGINAL MATRIX

MATRIX AFTER SORTING ROWS


Example 3

INPUT:
M = 11
N = 5

OUTPUT:
MATRIX SIZE OUT OF RANGE.
 */
public class RowSort
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class RowSort
     */
    public RowSort()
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