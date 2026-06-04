package arrays;
import java.util.*;

/**
 * Q1: Write a java program to accept students name and total marks obtained in 2 SDA's, for 15 students in a class. 
 * Sort the array based on total marks in ascending order using "Bubble Sort" and print teh details before sorting and after sorting.
 * Also print the student' name who got the highest mark;
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DDA
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String sn[] = new String[15];
        int tmks[] = new int[15];
        int t = 0; String t1 = "";

        for(int i = 0; i < 15; i++){
            System.out.println("Enter the Name of the Student: ");
            sn[i] = sc.nextLine();
            System.out.println("Enter the Total Marks of the Student: ");
            tmks[i] = sc.nextInt();
            sc.nextLine();
            System.out.println("-----------");
            if(i != 14)
                continue;
            System.out.println("-----------");
            System.out.println("The Student name and total marks: ");
            for(int j = 0; j < 15; j++)
                System.out.println(sn[j] + "\t" + tmks[j]);
        }
        //Sorting
        for(int i = 0; i < 14; i++){
            for(int j = 0; j < 14-i; j++){
                if(tmks[j] > tmks[j + 1]){//1st - 12/ 0th - 2
                    // For marks
                    t = tmks[j + 1];//12
                    tmks[j + 1] = tmks[j];//2
                    tmks[j] = t;//12

                    //For students
                    t1 = sn[j + 1];
                    sn[j + 1] = sn[j];
                    sn[j] = t1;
                }
            }
        }

        System.out.println("-----------");
        System.out.println("Sorted Array:");
        for(int j = 0; j < 15; j++){
            System.out.println(sn[j] + "\t" + tmks[j]);
        }

        System.out.println("-----------");
        System.out.println("Student who received the highest marks: \"" + sn[sn.length - 1] + "\"");
    }
}
