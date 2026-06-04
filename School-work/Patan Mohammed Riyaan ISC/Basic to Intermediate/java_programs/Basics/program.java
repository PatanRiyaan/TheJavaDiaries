package java_programs.Basics;


/**
 * Diplay Fibnocci Series, 0 1 1 2, 3 = 2 + 1, 5 = 2 + 3, 
 * Prime palindrome.
 * Accept a number, then n = 15, Consecutive number, n = 15, 4+5+6; 7+8;
 * @author (Patan Mohammed Riyaan)
 * @version (11.07.24)
 */
public class program
{
    private static boolean isPalindrome(int n){
        int rev = 0,  c = n;
        while(c != 0){
            rev = (rev*10) + (c % 10);
            c/=10;
        }
        return n == rev;
    }

    private static boolean isPrime(int n){
        int c = 0;
        for(int i = 1; i <= n ; i++){
            if(n % i == 0)
                c++;
        }
        return c == 2;
    }

    public static int primepal(int n){
        outer: while(isPrime(n)){
            while(isPalindrome(n)){
                System.out.println(n + " is a prime Plaindrome number!");
                break outer;
            }
        }
        if(!isPrime(n))
            System.out.println("not a prime Palindrome!");
        return 1;
    }

    public static String fibo(int n){
        String s = "0 1", s1 = "";
        int sum = 0; int c = 0, c1 = 1, c2 = 0, c3 = 0;
        //0 1 1 2 3
        System.out.print("0 1 ");
        for(int i = 0; i <= n; i++){
            c2 = c + c1;
            c = c1;
            c1 = c2;
            System.out.print(c2 + " ");
        }
        System.out.println();
        return s+s1;
    }

    //Method One
    public static void consec(int n){
        int sum = 0;
        for(int i = 1; i < n; i++){
            for(int j = i; j < n; j++){

                sum = 0;
                for(int t= i; t <= j; t++){
                    sum += t;
                }
                if(sum == n){
                    for(int k = i; k <= j; k++){
                        System.out.print(k + " ");
                    }
                    System.out.println();
                }

            }
        }
    }

    //Method Two
    static void findConsecutive(int n)
    {
        // note that we don't ever have to sum numbers > ceil(n/2)
        int start = 1;
        int end = (n + 1) / 2;//(16/2) = 8
        while (start < end){
            int sum = 0;
            for (int i = start; i <= end; i++){
                sum = sum + i;
                if (sum == n){
                    // found consecutive numbers & printing them
                    for (int j = start; j <= i; j++)
                        System.out.print(j + " ");
                    System.out.println();
                    break;
                }
                if (sum > n)
                    break;
            }
            sum = 0;
            start++;
        }
    }
}
