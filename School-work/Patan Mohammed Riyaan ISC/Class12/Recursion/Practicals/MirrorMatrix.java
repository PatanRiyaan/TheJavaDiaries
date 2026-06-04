package Recursion.Practicals;


/**
Write a program to declare a matrix A[][] of order (M × N) where ‘M’ is the number of rows and ‘N’ is the number of columns such that both M and N must be greater than 2 and less than 10. Allow the user to input integers into this matrix. Display appropriate error message for an invalid input.
Perform the following tasks on the matrix:
(a) Display the input matrix
(b) Create and display the mirror image matrix
(c) Calculate the sum of the four corner elements of the matrix and display

Test your program for the following data and some random data:

Example 1
INPUT:
M = 3
N = 4

8	7	9	3
-2	0	4	5
1	3	6	-4
OUTPUT:
ORIGINAL MATRIX

8	7	9	3
-2	0	4	5
1	3	6	-4
MIRROR MATRIX

3	9	7	8
5	4	0	-2
-4	6	3	1
SUM OF THE CORNER ELEMENTS = 8
Example 2
INPUT:
M = 2
N = 10
OUTPUT:
INVALID INPUT
 */
public class MirrorMatrix
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class MirrorMatrix
     */
    public MirrorMatrix()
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