package patan;
import java.util.*;
/**
 * Design a class ArmNum to check if a given is an armstrong number or not.
 * A number is said to be Armstrong if sum of it digits rasied to the power of the lenght of the number is equal to the number itself
 * 371, 1634,54748
 * Class Nmae: ArmNum
 * Data memerbs
 * n : to stroe the number
 * l = to stroe the length of the number
 * Methods: 
 * ArmNum(int nm): parameterised contructor to initalise the data memebr n = nm;
 * int sum_pow(int i) : returns the sum of each digit raidsed to the power of the length of the number using reursive method
 * void isArmstrong(): checks whether the given number is armstrong or not by invoking sum_pow and displays the result
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArmNum
{
    int n, l;
    ArmNum(int nm)
    {
        n = nm;
        l = Integer.toString(n).length();
    }

    int sum_pow(int i)
    {
        if(i < 10)
            return (int)Math.pow (i, l);
        return (int)Math.pow(i % 10, l) + sum_pow(i / 10);
     }

    void isArmstrong()
    {
        if(sum_pow(n) == n)
            System.out.println("Amrstrong number");
        else
            System.out.println("Not a Amrstrong number");
    }
}

