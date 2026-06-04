package Recursion.Practicals;


/**
Write a program to declare a matrix A[][] of order (M × N) where ‘M’ is the number of rows and ‘N’ is the number of columns such that both M and N must be greater than 2 and less than 10. Allow the user to input integers into this matrix. Display appropriate error message for an invalid input.

Perform the following tasks on the matrix:
(a) Display the input matrix.
(b) Shift each row one step upwards so the first row becomes the last row, 2nd row will be the 1st row and so on.
(c) Display the rotated matrix along with the highest element and its location in the matrix.
Example 1
INPUT:
M = 3
N = 4
Enter elements in the matrix:

100	90	87	76
200	500	167	998
77	567	89	254
OUTPUT:
FORMED MATRIX AFTER ROTATING:

200	500	167	998
77	567	89	254
100	90	87	76
Highest element: 998 (Row: 0 and Column: 3)
Example 2
INPUT:
M = 4
N = 3
Enter elements in the matrix:

54	120	187
78	55	289
134	67	89
63	341	122
OUTPUT:
FORMED MATRIX AFTER ROTATING:

78	55	289
134	67	89
63	341	122
54	120	187
Highest element: 341 (Row: 2 and Column: 1)
Example 3
INPUT:
M = 2
N = 3
OUTPUT: SIZE IS OUT OF RANGE. INVALID ENTRY.
 */
public class MAtrix2025
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class MAtrix2025
     */
    public MAtrix2025()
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