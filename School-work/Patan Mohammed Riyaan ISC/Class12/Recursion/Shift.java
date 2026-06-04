package Recursion;

import java.util.Scanner;
class Shift{
    int mat[][];
    int m;
    int n;
    public Shift(int mm, int nn){
        m = mm;
        n = nn;
        if(m > 5)
            m = 5;
        if(n > 5)
            n = 5;
        mat = new int[m][n];
    }
    public void input(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter matrix elements:");
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                mat[i][j] = Integer.parseInt(in.nextLine());
            }
        }
    }
    public void cyclic(Shift p){
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(i == 0)
                    this.mat[m - 1][j] = p.mat[i][j];
                else
                    this.mat[i - 1][j] = p.mat[i][j];
            }
        }
    }
    public void display(){
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++)
                System.out.print(mat[i][j] + "\t");
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int rows = Integer.parseInt(in.nextLine());
        System.out.print("Number of columns: ");
        int cols = Integer.parseInt(in.nextLine());
        Shift x = new Shift(rows, cols);
        x.input();
        System.out.println("Original Matrix");
        x.display();
        Shift y = new Shift(rows, cols);
        y.cyclic(x);
        System.out.println("New Matrix");
        y.display();
    }
}