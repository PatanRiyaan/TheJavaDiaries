package BounteousNature.PYQSCODE;


/**
 * Write a description of class Doubt here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Doubt
{
    String getPart(String str, int b, int h)
{
    int beg = b;
    int end = b + h - 1;
    String g = "";

    while (beg <= end && beg >= 0 && end < str.length())
    {
        g += str.charAt(beg);
        beg++;
    }

    return g;
}
}