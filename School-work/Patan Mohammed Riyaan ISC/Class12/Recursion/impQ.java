package Recursion;

/**
 */
public class impQ
{
    int solve(int m, int n){
        //calculates the square root of a number
        int k = 1; 
        if(m < 0)
            return -k;
        else if(m == 0)
            return m;
        else 
            return k + solve(m-n, n+2);
    }

    boolean duck(int a)// a duck number is a number with zero present in it.
    {
        int f = -1; 
        if(a == 0) return true;
        for(int i = a; i != 0; i/=10) //?1? = i/=10
        {
            int c = i % 10;
            if(c == 0)//?2? = 0
            {
                f = 1; break;
            }
        }
        return (f == -1) ? false : true;
    }

    //to calculate the smallest digit
    int small_dig(int n){
        int min = n; //?1? = n
        while(n!=0){
            int q = n/10;
            int r = n - q*10;//?2? = n - q
            min = r > min ? min : r; //?3? = min
            n = q;
        }
        return min;
    }

    int task(int m, int n){
        if(m == n)  return m;
        else if(m > n) return task(m-n, n);
        else return task(m, n-m);
    }

    int simple(int x){
        return (x <= 0) ? 0 : x + simple(x/10);
    }

    static int rev = 0;
    int reverse(int nn) {
        if (nn == 0) {
            int result = rev;
            rev = 0; // reset for future calls
            return result;
        }
        rev = rev * 10 + nn % 10;
        return reverse(nn / 10);
    }

}