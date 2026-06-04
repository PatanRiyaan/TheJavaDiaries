package java_programs.functions;
import java.util.*;
/**
 * A Mobius function M(N) returns the value -1 or 0 or 1 for A NARTURAL NUMBER(N) by the following conditions are defined:
 * M(N) = 1 if N = 1
 * M(N) = 0 if any prime factor of N is contained more than once.
 * M(N) = (-1)^p if N is the product of 'p' distinct prime factors
 * 
 * WAP to accept a positive natiral number (N) and display the MOBIUS result with proper message.
 * Design your program which will enable the output in the format given below:
 * 78 = 2 x 3 x 13
 * NUMBER OF DISTINCT PRIME FACTORS = 3
 * M(78) = (-1)^3 = -1
 * 
 * 34 = 2 x 17
 * NUMBER OF DISTINCT PRIME FACTORS = 2
 * M(78) = (-1)^2 = 1
 * 
 * 12 = 2 x 2 x 3
 * DUPLICATE PRIME FACTORS
 * M(12) = 0
 * 
 * 1 = 1
 * OUTPUT: 1 X 1
 * NO PRIME FACTORS
 * M(1) = 1;
 * 
 * @author (Patan Mohammed Riyaan)
 * @version (22-11-2024)
 */
public class Mobius
{
    static Scanner sc = new Scanner(System.in);
    int N;String fac, prompt;
    int M;
    public Mobius(){
        M = 0;
        N = 0;
        fac = "";
        prompt = "";
    }

    public void accept(){
        System.out.println("Enter the value of N: ");
        N = sc.nextInt();
        if(N ==1){
            System.out.println("1 x 1");
            System.out.println("NO PRIME FACTORS");
            System.out.println("M(1) = 1");
            System.exit(0);            
        }
        if(N <= 0){
            System.out.println("N can't be a whole number of Integer!");
            System.exit(0);
        }
    }

    public boolean isPrime(int i){
        int c = 0;
        for(int j = 1; j <= i; j++){
            if(i % j == 0)
                c++;
        }
        return c == 2;
    }

    public void calcMob(){
        //finding prime factors
        int i = 1, counter = 0, fact = 0;
        String c = fac;
        boolean dup = false;
        int x = N;
        while(x != 0 || x != 1){
            if(isPrime(i)){
                while(x % i == 0){
                    x = x/i;
                    fac += i + "x";
                    counter++;
                }
            }
            i++;
            if(counter > 1){
                dup = true;
            }
            counter = 0;
            if(i == N)
                break;
        }
        counter = 0;
        if(dup){
            prompt = "DUPLICATE PRIME FACTORS";
            M = 0;
        } else{
            if(!isPrime(N)){
                for(int k = 0; k < fac.length(); k++){
                    if(fac.charAt(k) == 'x'){
                        counter++;
                    }
                }
            } else
                counter = 1;
            prompt = "NUMBER OF DISTINCT PRIME FACTORS = " + counter;
            M = (int)(Math.pow(-1, counter));
        }
    }

    public void display(){
        System.out.println(N +" = " + fac.substring(0, fac.length()-1));
        System.out.println(prompt);
        System.out.println("M(" + N + ") = " + M);
    }

    public static void main(){
        Mobius ob = new Mobius();
        ob.accept();
        ob.calcMob();
        ob.display();
    }
}
