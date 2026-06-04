package patan;

import java.util.*;
/**
 * Write a description of class CardGame here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class CardGame
{
    int cards[];
    int cap; static int top;

    CardGame(int cc)
    {
        cap = cc;
        cards = new int[cap];
        top = -1;
    }

    void addCard(int v){
        //To check if stack is full
        if(top >= cap-1)
            System.out.println("Card Pile is full");
        else
            cards[++top] = v;
    }

    int drawCard(){
        if(top <= -1)
            return -999;
        else{
            return cards[top];
        }
    }

    void display(){
        if(top <= -1)
            System.out.println("Card Pile is EMPTY");
        for(int i = top; i > -1; i--){
            System.out.print(cards[i]+" ");
        }
        System.out.println();
    }

    static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the capcaity of the cards deck");
        int cc = sc.nextInt();
        CardGame I = new CardGame(cc);
        boolean x = true;
        while(x){
            System.out.println("Enter the following to perform the functions as and when necessary: ");
            System.out.println("1 : Insert a Card");
            System.out.println("2 : Draw a Card");
            System.out.println("3 : Exit the loop");

            System.out.println("Enter your choice: ");
            int n = sc.nextInt();
            switch(n){
                case 1:
                    System.out.println("Enter the number to be inserted: ");
                    int v = sc.nextInt();
                    I.addCard(v);
                    break;
                case 2:
                    if(I.drawCard() != -999){
                        System.out.println("The Elements removed is : " + I.drawCard());
                        top--;
                    }

                    else
                        System.out.println("Card Deck is Empty");
                    break;
                case 3:
                    I.display();
                    x = false;
                    break; 
                default: 
                    System.out.println("Invalid Choice!");
            }
            I.display();
        }
        System.out.println("x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x;x");
    }
}
