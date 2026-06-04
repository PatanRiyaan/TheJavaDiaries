package Recursion.Practicals;


/**
Question 2
Write a program to declare a single-dimensional array a[] and a square matrix b[][] of size N, where N > 2 and N < 10. Allow the user to input positive integers into the single dimensional array.

Perform the following tasks on the matrix:

Sort the elements of the single-dimensional array in ascending order using any standard sorting technique and display the sorted elements.
Fill the square matrix b[][] in the following format:
If the array a[] = {5, 2, 8, 1} then, after sorting a[] = {1, 2, 5, 8}
Then, the matrix b[][] would fill as below:
1
2
5
8
1
2
5
1
1
2
1
2
1
1
2
5
1
1
1
1
?
  
2
2
2
1
?
  
5
5
1
2
?
  
8
1
2
5
?
 

Display the filled matrix in the above format.
Test your program for the following data and some random data:

Example 1

INPUT:
N = 3
ENTER ELEMENTS OF SINGLE DIMENSIONAL ARRAY: 3 1 7

OUTPUT:
SORTED ARRAY: 1 3 7
FILLED MATRIX

1
3
7
1
3
1
1
1
3
1
1
1
?
  
3
3
1
?
  
7
1
3
?

 */
public class Array
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class Array
     */
    public Array()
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