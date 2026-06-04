package BounteousNature.PYQSCODE;
/**
A Harshard Binary Number is binary numberwith atleast three digits
whose decimal equivalent is divisibile by the nuber of 1's in it.
e.g., 1100 = 12 12/2 = 6 -> HBN
10101 = 21, Number of 1s = 3, 21/3 = 7 -> HBN
 */
public class BinHarshad
{
    long num, sum = 0;
    BinHarshad(){
        num  = 0;
    }
    void accept(){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter the binary number: ");
        num = sc.nextInt();
    }
    int countOnes(long k){
        return (k == 0) ? (int)0 : (int)(k % 10 + countOnes(k/10));        
    }
    long toDecimal(long k, int base){
        if( k == 0) return 0;
        //k%10 * base to the power of count++;
        return (k % 10 * (long)Math.pow(2, base)) + toDecimal(k/10, base+1);
    }
    void check(){
        if(toDecimal(num, 0) % countOnes(num) == 0){
            System.out.println(num + ", is a Binary Harshad Number!");
            return;
        }
        System.out.println(num + ", is Not a Binary Harshad Number!");
    }
    public static void main(){
        BinHarshad ob = new BinHarshad();
        ob.accept();
        ob.check();
    }
}