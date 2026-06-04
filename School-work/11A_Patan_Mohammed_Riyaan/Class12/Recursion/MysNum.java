package Recursion;
import java.util.*;
/**
[Mystery Number - if the number can be expressed by the sum of two numbers. Note thhat these two numbers must be reverse of eachother.]
It lies from 22 to 198 => (22 <= N <= 198) It is called mytery numbers because these are the multiples of 11, and the sm of place values of unit (1) and tens (10) place in decimal numeration.
Example 01: INPUT: 132
working: 132/11 = 12 which is obtained by adding 9 + 3 and 93+39 = 132
OUTPUT: 132 is a mystery number
Example 02: INPUT: 154
working: 154/11 = 14 which is obtained by adding 6 + 8 and 68+86 = 154
OUTPUT: 154 is a mystery number
176
 */
public class MysNum
{
    int n;
    MysNum(){ n = 0;}
    int revNum(int num){
        int ret = 0;
        while(num != 0){ret = ret*10 + num%10; num/=10; }
        return ret;
    }
    int checkMys(int ad1, int ad2){
        int num = Integer.valueOf(ad1 + "" + ad2 + "");
        int renum = revNum(num);
        return (num+renum);
    }

    void input(){
        int k = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number from 22 and 198, a multiple of 11:");
        n = sc.nextInt();
        int h = (int)n/11;
        if(n < 22 || n > 198 && n % 11 == 0) {System.out.println("INVALID INPUT"); System.exit(0);}
        for(int i = 1; i <= h; i++){
            k = checkMys(i, (h-i));
            if(k == n){
                System.out.println(n + " is a mystery number.");
                break;
            }
        }
    }
}
