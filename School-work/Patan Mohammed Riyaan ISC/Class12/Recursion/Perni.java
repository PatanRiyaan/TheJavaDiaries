package Recursion;
import java.util.*;
/*
 * Since it is already a binary number so sum of digits gives the numbers of ones.
 */
public class Perni
{
    int num, c1;
    Perni(){ num = 0; c1 = 0;}

    void accept(){Scanner sc = new Scanner(System.in);System.out.println("Enter the Binary Number: "); num = sc.nextInt();}

    int cOne(int k){if(k == 0) return 0; return(countOne(k/10) + (k % 10));}

    int countOne(int k){
        if(k % 10 == 1) c1++;
        if(k == 0){
            return c1;
        }
        return cOne(k/10);
    }

    void check(){int x = countOne(num), c = 0; for(int i = 1; i <= x; i++) if(x % i == 0) c++; System.out.println((c == 2) ? ("Number: " + num + ", is Pernious Number") : "Not a Pernious Number");}

    public static void main(){Perni ob = new Perni(); ob.accept(); ob.check();}
}
