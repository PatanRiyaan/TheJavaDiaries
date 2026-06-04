package functions;

 
import java.util.*;
/**
 * 1'st find maximum consecutive 1's 
 * and replace zeroes before and after the set of consecutive one's
 * one before one after and continue;
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class awesomeProgram
{
    long k;
    static Scanner sc = new Scanner(System.in);
    awesomeProgram(){
        k = 0;
    }

    void prlong(long n[], long len){
        System.out.print("{");
        for(int i = 0; i < len; i++){
            System.out.print(n[i] + ",");
        }
        System.out.print("}");
        System.out.println();
    }

    void accept(){
        System.out.println("Enter a binary equivalent: ");
        long n = sc.nextLong();
        int len = (int)Long.toString(n).length();
        long nums[] = new long[len];
        int i = 0, no_of_zero = 0;
        while(n != 0){
            if(n % 10 == 1 || n % 10 == 0){
                nums[len-1-i] = n % 10;
                i++;
            } else
            {
                System.out.println("Doesnot contain 0's and 1's!");
                break;
            }
            n/=10;
        }
        System.out.println("Number of zeroes is: " + no_of_zero);

        System.out.println("Enter the number of swaps or flips k: ");
        k = sc.nextLong();
        // if(k > no_of_zero)
        // {
        // System.out.println("The number of flips exceed number of zero's in the given binary number");
        // System.out.prlongln("The Maximum number of Consecutive 1's is: " + (len-1));
        // System.exit(0);
        // }

        System.out.println("The Binary number is: ");
        prlong(nums, len);
        System.out.println("The number of swaps is: " + k);  
        calculate(nums, len);
    }

    void calculate(long n[], long len){
        long t = 0;
        outer: for(int i = 0; i < len; i++){
            if(n[i] != 1){

                for(int j = i; j < len; j++){//found a zero

                    inner: for(int kx = j+1; kx < len-1; kx++){
                        if(k > 0){
                            
                            if(n[kx] == 1){
                                t = n[kx];
                                n[kx] = n[j];
                                n[j] = t;
                                k--;
                                System.out.println("Change @ index: " + kx + ", the value of k: " + k);
                                break inner;
                            }
                            
                        }
                        else{
                            break outer;
                        }

                    }

                }

            }
        }
        prlong(n, len);
    }

    public static void main(){
        awesomeProgram ob = new awesomeProgram();
        ob.accept();
    }
}
