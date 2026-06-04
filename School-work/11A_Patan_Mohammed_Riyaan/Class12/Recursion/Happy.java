package Recursion;
import java.util.*;
public class Happy{
    int n, sum = 0;
    Happy(){n=0;}
    void getnum(int nn){n=nn;}
    int sum_sq_digits(int x){
        sum += (x%10) * (x%10);
        if(sum > 9){
            if(x == 0) x = sum;
            //if sum == x == 1
            if(sum == x) return 1;
            if(sum < 10 && sum != 1)return 0;
            return sum_sq_digits(x/10);
        }
        return sum_sq_digits(x/10);
    }
    void ishappy(){
        if(sum_sq_digits(n) == 1)   System.out.println("It is a Happy Number");
        else    System.out.println("It is not a Happy Number");
    }
    public static void main(){
        Happy ob= new Happy();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int nn = sc.nextInt(); ob.getnum(nn); ob.ishappy();
    }
}
