package Recursion.ObjectBase;
import java.util.*;
public class Sports2
{
    double height[]; String name; int n, idx, sum;
    Sports2(){height = new double[100]; for(int i =0; i < height.length; i++) height[i] = 0.0D; n = 0; name = ""; idx = 0; sum = 0; }

    Sports2(int n, String name){this(); this.n = n; this.name = name;}

    void fillHeight(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the height one by one: ");
        for(int i = 0; i < n; i++){
            System.out.println("Height of Person " + (i+1));
        }
    }

    public double averageHeight() {double s= 0;
        for(double h: height)
            s = s + h;
        return sum/n;
    }

    String comapre(Sports2 s1, Sports2 s2){
        String msg = "";
        if(s1.averageHeight() == s2.averageHeight()){
            msg = "Both teams have the same average height";
        }
        else if(s1.averageHeight() > s2.averageHeight())
            msg = ((s1.name + " has a higher height average."));
        else
            msg = ((s2.name + " has a higher time average."));
        return msg;
    }

    void display(String msg){
        System.out.println(msg);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total number of players: ");
        int nn = sc.nextInt();
        Sports2 ob = new Sports2();
        Sports2 s1 = new Sports2(nn, "Bharat");
        Sports2 s2 = new Sports2(nn, "Kilo");
        System.out.println("Team 1: ");
        s1.fillHeight();
        System.out.println("Team 2: ");
        s2.fillHeight();
        ob.display(ob.comapre(s1, s2));
    }
}
