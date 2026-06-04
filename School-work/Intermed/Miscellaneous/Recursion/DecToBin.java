package Recursion;
import java.util.*;
public class DecToBin
{
    int bin(int n){
        return (n == 0) ? 0 : (n%2) + 10 * bin(n/2);
    }
}
