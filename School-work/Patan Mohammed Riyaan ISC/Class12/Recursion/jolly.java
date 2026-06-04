package Recursion;


/**
 * Write a description of class jolly here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jolly
{
   int large(int x[], int n, int m)
   {
       if(n < 0 ) return m;
       else if(n < x.length) m = (x[n] > m) ? x[n] : m;
       return large(x, --n, m);
   }
}
