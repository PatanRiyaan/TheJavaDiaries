package Recursion;

import java.util.Scanner;
class Adder{
    Scanner sc = new Scanner(System.in);
    int a[] = new int[2];
    Adder(){
        a[0] = 0;
        a[1] = 0;
    }
    void readtime(){
        System.out.println("Enter hours and minutes: ");
        a[0] = sc.nextInt();
        a[1] = sc.nextInt();
        System.out.println(a[0]+" hours "+a[1]+" minutes");
        System.out.println();
    }
    void addtime(Adder X, Adder Y){
        a[1] = (X.a[1]+Y.a[1])%60;
        a[0] = X.a[0]+Y.a[0] + (X.a[1]+Y.a[1])/60;
    }
    void displaytime(){
        System.out.print("The total time is: ");
        System.out.println(a[0]+" hours "+a[1]+" minutes");
    }
    public static void main(){
        Adder time1 = new Adder();
        Adder time2 = new Adder();
        Adder timeres = new Adder();
        time1.readtime();
        time2.readtime();
        timeres.addtime(time1, time2);
        timeres.displaytime();
    }
}
