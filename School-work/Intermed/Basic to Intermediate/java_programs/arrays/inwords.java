package java_programs.arrays;
import java.util.*;
class inwords

{
    public static void main(String args[])
    {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter the number");
        int no=s.nextInt();
        int n, len, num=0;
        n=no;
        int i = 0;
        while(n != 0){
            i++; 
            n/=10;
        }
        n = no;
        len=0;
        int a[]=new int[i];// A four Digit Number
        String word[]={"ONE","TWO","THREE","FOUR","FIVE","SIX","SEVEN","EIGHT","NINE","TEN",
            "ELEVEN","TWELVE","THIRTEEN","FOURTEEN","FITEEN","SIXTEEN","SEVENTEEN","EIGHTEEN","NINETEEN","TWENTY",
            "THIRTY","FORTY","FIFTY","SIXTY","SEVENTY","EIGHTY","NINETY","HUNDRED","THOUSAND"};
        while(n!=0)
        {
            a[--i]=n%10;//stroing each number in an array of size 4
            n=n/10;
        }
        while(i!=0)
        {
            a[--i]=0;
            System.out.println("a[--i] => " + a[--i]);
        }
        if(a[0]!=0)
        {
            System.out.print(word[a[0]-1]+" "+word[28]+" ");
        }
        if(a[1]!=0)
        {
            System.out.print(word[a[1]-1]+" "+word[27]+" ");
        }
        if(a[2]!=0)
        {
            if(a[2]>=2)
            {
                System.out.print(word[a[2]+17]+" ");
                if(a[3]!=0)
                    System.out.print(word[a[3]-1]+" ");
            }
            if(a[2]==1)
            {
                System.out.print(word[a[3]+9]);
            }
        }
        else if(a[2]==0&&a[3]!=0)
        {
            System.out.print(word[a[3]-1]);
        }
    }
}


        
