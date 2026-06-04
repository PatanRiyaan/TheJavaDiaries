package java_programs.functions;
import java.util.*;
/**
 * 3. Bouncy Number:
 * if the digits of the numbers are unsorted, e.g., 22344 (not a bouncy number, ascending), 
 * 7410 (not a bouncy number, descendiing)
 * Note: number should be greater than hundred
 * Write a program to accept a number to check whether it is bouncy number or not and display
 * default constructor, void accept, void calcualte, and void display();
 * 12435
 * 1441
 * 1231
 * 5431
 * 538
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class BouncyNumber
{
    String N1; int N;
    boolean isBouncy;
    BouncyNumber(){
        N = 0; N1 = "";
        isBouncy = false;
    }

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        N = sc.nextInt();
        N1 = Integer.toString(N);
        if(N < 100){
            System.out.println("Number must be greater than 100");
            System.exit(0);
        }
    }

    void calculate(){
        int as[] = new int[N1.length()]; 
        int des[] = new int[N1.length()];
        int nx = N, i = 0, p = N1.length(), j =0;
        String as1 = ""; String des1 = "";
        while(nx != 0){
            as[i] = nx%10;
            des[i] = nx%10;
            nx/=10;
            i++;
        }
        //Arrange the numbers: 
        for(i = 0; i < p-1; i++){
            int min = i;
            int max = i;
            for(j = i+1; j < p; j++){
                if(as[min] > as[j]){
                    min = j;
                }
                if(des[max] < des[j]){
                    max = j;
                }
            }
            int t = as[min];
            as[min] = as[i];
            as[i] = t;

            t = des[max];
            des[max] = des[i];
            des[i] = t;
        }
        for(i = 0; i < p; i++){
            System.out.print(as[i] + " ");
            as1 += as[i];
        } System.out.println();
        for(i = 0; i < p; i++){
            System.out.print(des[i] + " ");
            des1 += des[i];
        } System.out.println();
        if(N1.equals(as1) || N1.equals(des1)){
            isBouncy = false;
        } else{
            isBouncy = true;
        }
    }

    void display(){
        if(isBouncy){
            System.out.println(N + " : is a bouncy number!");
        } else
            System.out.println(N + " : is not a bouncy number!");
    }

    public static void main(){
        BouncyNumber ob = new BouncyNumber();
        ob.accept();
        ob.calculate();
        ob.display();
    }
}
