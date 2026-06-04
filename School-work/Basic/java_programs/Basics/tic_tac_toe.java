package Basics;


import java.util.*;
/**
 * @author (Patan Mohammed Riyaan)
 * @version (08.07.24)
 */
public class tic_tac_toe
{
    static Scanner sc = new Scanner(System.in);

    public static void print(char d[][]){
        for(int i = 0; i < 3; i++){
            System.out.print(" | ");
            for(int j = 0; j < 3; j++){
                System.out.print(d[i][j] + " | ");
            }
            System.out.println();
        }
        if(isDiagonal(d)){
            System.out.println("Well Played!)");
        }else if(isStraight(d)){
            System.out.println("Well Played !)");
        }

    }

    public static boolean isDiagonal(char d[][]){
        int x = 0, o = 0, xr = 0, or = 0, k = 2;
        //left to right and right to left.
        for(int i = 0; i < 3; i++){
            if(d[i][i] == 'X'){
                x++;
            } else if(d[i][i] == 'O')
                o++;
        }
        k = 2;
        for(int i = 0; i < 3; i++){

            if(d[i][k] == 'X')
                xr++;
            else if(d[i][k] == 'O')
                or++;
            k--;
        }
        if(x >= 3 || xr >= 3)
            System.out.println("X - Wins! ;)");
        else if(o >= 3 || or >= 3)
            System.out.println("O - Wins! ;)");
        else System.out.println("Try Again :)");

        if(x >= 3 || o >= 3 || xr >= 3 || or >= 3)
            return true;
        else
            return false;
    }

    public static boolean isStraight(char d[][]){
        //declarations:
        int x = 0, o = 0;
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(d[i][j] == 'X')
                    x++;
                else if(d[i][j] == 'O')
                    o++;
            }
            if(x >= 3){
                System.out.println("X - Wins! ;)"); break;
            }
            else if(o >= 3){
                System.out.println("O - Wins! ;)"); break;
            }
            x = 0; o = 0;
        }

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(d[j][i] == 'X')//jth column willl be 0 i
                    x++;
                else if(d[j][i] == 'O')
                    o++;
            }
            if(x >= 3){
                System.out.println("X - Wins! ;)"); break;
            }
            else if(o >= 3){
                System.out.println("O - Wins! ;)"); break;
            }
            x = 0; o = 0;
        }

        if(x >= 3 || o >= 3)
            return true;
        else
            return false;
    }

    public static void example(){
        System.out.println(" | X | X | X |  \n"+ " | O | O | O |  \n"+ " | X | X | X |  ");
    }

    public static void main(){
        //All declarations:
        int r = 0, c = 0, count = 0;
        char d[][] = new char[3][3];

        //filling all elemetns with space initally.
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                d[i][j] = ' ';
            }
        }

        //Loopruns for 9 times

        outer: for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.println("-------------------");
                System.out.println("Enter the row number from 0 to 2");
                r = sc.nextInt();
                System.out.println("Enter the column number from 0 to 2");
                c = sc.nextInt();

                System.out.println("Enter either \'X\' or \'O\'");
                char ch = sc.next().charAt(0);
                if(ch == 'X'){
                    ch = 'X';
                    System.out.println("Next is \'O\' 's turn");
                }
                if(ch == 'O'){
                    ch = 'O';
                    System.out.println("Next is \'X\' 's turn");
                }
                d[r][c] = ch;
                count++;
                for(int m = 0; m < 3; m++){
                    System.out.print(" | ");
                    for(int n = 0; n < 3; n++){
                        System.out.print(d[m][n] + " | ");
                    }
                    System.out.println();
                }
                if(isDiagonal(d)){
                    System.out.println("Well Played!)");
                }else if(isStraight(d)){
                    System.out.println("Well Played !)");
                }
                if(isDiagonal(d) || isStraight(d))
                    break outer;
            }
            System.out.println();
        }

        System.out.println("Final: ");
        print(d);
        char re[][] = {
                //row 1
                {'X', 'X', 'O'},
                //row 2
                {'X', 'O', 'X'},
                //row 3
                {'O', 'O', 'X'}
            };

        char res[][] = d;
        // if(isDiagonal(re)){
        // System.out.println("Well Played!)");
        // }else if(isStraight(re)){
        // System.out.println("Well Played !)");
        // }else System.out.println("Better Luck Next Time !)");

    }
}
