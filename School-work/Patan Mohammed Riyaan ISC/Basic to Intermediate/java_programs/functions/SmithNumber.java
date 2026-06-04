package java_programs.functions;
import java.util.*;
/**
 * 4. Smith Number: A smith number is a composite number whose sum of the digits 
 * equals the sum of its PRIME factors
 * e.g., 85, Sum of digits: 8 + 5 = 13, 
 * factors: 5, 17 => Sum of each digit of the factors: 5 + 1 + 7 = 13
 * default constructor, void accept, void calcualte, and void display();
 * WAP
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class SmithNumber
{
    int N, sum, fac;
    int f1, f2;
    static Scanner sc = new Scanner(System.in);
    SmithNumber(){
        N = 0; sum = 0; fac = 0; f1= 0; f2 = 0;
    }

    boolean isPrime(int n){
        int c = 0; 
        for(int i = 1; i <= n; i++){
            if(n % i == 0){
                c++;
            }
        }
        return (c==2);
    }

    void primeFact(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if((i*j) == N){

                    if(isPrime(i) && isPrime(j)){
                        f1 = i;
                        f2 = j;
                        calculate();
                    }

                }
            }
        }  
    }

    void calculate(){
        int fac1 = f1, fac2 = f2;
        while(fac1 != 0){
            fac += fac1%10;
            fac1/=10;
        }

        while(fac2 != 0){
            fac += fac2%10;
            fac2/=10;
        }

        display();
    }

    void accept(){
        System.out.println("Enter a number(Composite): ");
        N = sc.nextInt();
        if(isPrime(N)){
            System.out.println("It is a prime number, Try Again!");
            System.exit(0);
        }
        int nx = N;
        while(nx != 0){
            sum += nx%10;
            nx/=10;
        }
        System.out.println("Finding the prime factors: ");
        primeFact(N);
    }

    void display(){
        if(sum == fac){
            System.out.println("It is a Smith Number");
            System.out.println("The sum of the numbers digits: " + sum);
            System.out.println("The sum of the factors (" + f1 + ", " + f2 + "): " + fac);
            System.exit(0);
        } else
            System.out.println("Not A simith Number!");
    }

    public static void main(){
        SmithNumber ob = new SmithNumber();
        ob.accept();
    }
}
