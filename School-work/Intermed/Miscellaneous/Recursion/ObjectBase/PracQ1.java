package Recursion.ObjectBase;
import java.util.*;
/**
A company manufactures packing carton in four sizes: 6 boxes, 12 boxes, 24 boxes, and 48 boxes.
Design a program to accept the number of boxes to be packed (N) by the user maximum upto 1000 boxes and display the break-up of the cartons used in descending order of capacity.
preference should be given to the highest capacity available and if boxes left are less than 6, an extra carton of capacity 6 should be used.
 */
public class PracQ1
{
    int N, n = 0;
    int size[] = {48, 24, 12, 6};
    PracQ1(){
        N = 0;
    }

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number of boxes: (1 <= N <= 1000)");
        N = sc.nextInt();
        if(N < 1000 && N > 0)
            recloop(N, 0);
        else System.out.println("Maximum Capcity: 1000");
    }

    void loop(int c){
        n = 0;
        for(int i = 0; i < size.length; i++){
            n = n + (int)(c/ size[i]);
            int p = size[i] * (int)(c/ size[i]);
            if(p != 0){
                System.out.println(size[i] + " * " + (int)(c/ size[i]) + " = " + p);
                c = c - p;
            }
        }
        if(c < 6 && c > 0){ n++; display(c);}
        else display(c);
    }

    void recloop(int c, int i){
        if(i == size.length) {display(c); return;}
        int p = size[i] * (int)(c/ size[i]);
        n = n + (int)(c/ size[i]);
        if(p!= 0){
            System.out.println(size[i] + " * " + (int)(c/ size[i]) + " = " + p);
            if(c-p < 6) n++;
            recloop(c-p, i + 1);}
        else recloop(c, i + 1);
    }

    void display(int c){
        System.out.println("Remaining boxes = " + c);
        System.out.println("Total number of boxes = " + N);
        System.out.println("Total number of cartons = " + n);
    }

}
