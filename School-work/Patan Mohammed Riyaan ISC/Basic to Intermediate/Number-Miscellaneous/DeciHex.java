import java.util.*;
public class DeciHex
{
    static Scanner sc = new Scanner(System.in);
    int num;
    String hexa;
    DeciHex()
    {
        num = 0;
        hexa = "";
    }

    void getNum()
    {
        System.out.println("Enter a positive Integer number: ");
        num = sc.nextInt();
        if(num < 0)
            System.exit(0);
    }

    void convert(int n)
    {
        if(n == 0)
        return;
        //Ideal Method
        //1. Divide the number by 16 continously until you get any number b/w 1 to 15(F);
        //2. If no > 9 the use: 10 - A, 11 - B,12 - C, 13 - D, 14 - E, 15 - F
        //3. eg, 16 / 16 = 1 with 0 as reminder => (16)decimal = (10)hexa
        convert(n/16);
        int rem = n%16;
        //Recursive method
        if (rem < 10) {
            System.out.print(rem); // If remainder is less than 10, print as a digit
        } else {
            System.out.print((char) (rem - 10 + 'A')); // If remainder is 10 or more, print A-F
        }
        //Base statement can be: if remainder no < 16, then stop
        //Recursive: if remainder > 16, then continue;
    }

    void display()
    {
        System.out.println("The Decimal Equivalent is: " + num); 
        convert(num);
    }

    public static void main()
    {
        DeciHex computer = new DeciHex();
        computer.getNum();
        computer.display();
    }
}