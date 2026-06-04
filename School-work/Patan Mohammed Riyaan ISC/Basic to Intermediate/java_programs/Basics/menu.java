package java_programs.Basics;

import java.util.*;
/**
 * Write a description of class menu here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (4.07.24)
 */
public class menu
{
    public static int add(int n, int m){
        return (n + m);    
    }  

    public static int sub(int n, int m){
        return (Math.max(n, m) - Math.min(n, m));    
    }  

    public static int div(int n, int m){
        return (n / m);    
    } 

    public static int mul(int n, int m){
        return (n * m);    
    } 

    public static void main(){
        Scanner sc = new Scanner(System.in);
        menu ob = new menu();
        String c = "Y";
        do{
            System.out.println("Enter the values of M and N: ");
            int m = sc.nextInt();
            System.out.println("Enter the values of M and N: ");
            int n = sc.nextInt();

            System.out.println("Addition " + add(m, n));
            System.out.println("Subtraction " + sub(m, n));
            System.out.println("Multiplication " + mul(m, n));
            System.out.println("Division " + div(m, n));
            sc.nextLine();
            System.out.println("Enter \'Y\' to Continue or \'N\' to Terminate:");
            c = sc.nextLine();
        }while(c.equals("Y"));
        System.out.println("Program Terminated!!!");
    }
}
