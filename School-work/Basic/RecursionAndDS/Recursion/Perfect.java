package Recursion;
import java.util.*;
public class Perfect{
    int num;
    Perfect(){num = 0;}

    void input(){
        Scanner sc = new Scanner(System.in); 
        System.out.println("Enter a positive Integer: "); 
        num = sc.nextInt();}

    int sumoffactors(int i){
        if(i == 1) return 1;
        int n = num % i;
        if(n == 0) return i + sumoffactors(--i);
        else return sumoffactors(--i);
    } 

    void isPerfect(){ 
        int n = sumoffactors(num-1); 
        System.out.println((n == num) ? ("Number: " + num + ", is a Perfect Number") : ("Number is not a Perfect number"));}

    public static void main(String args[]){ Perfect ob = new Perfect(); ob.input(); ob.isPerfect();}
}
