package patan;


/**
 * Write a description of class magicfunc here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DectoBin
{
    int magicfun(int n)
    {
        if(n == 0)
        return 0;
        else
        return magicfun(n/2) * 10 + (n%2);
    }
}
