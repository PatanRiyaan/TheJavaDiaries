package java_programs.functions;
import java.util.*;
/**
 * Design a class SortSearch with the following details
 * class name: SortSearch
 * Data Members:
 * int arr[] = an integer array to store maximum 100 elements
 * item = an integer to search in the arry arr[]
 * Memeber Functions: 
 * SortSearch(): assign 0 to each initial memeory location of the array and 0 to item and N
 * SortSearch(int L): assign L to N;
 * void input(): ;
 * void bubbleSort(): sort the array in ascending order
 * void binSearch(): Search for item in the array arr[] using binary search
 * void dislay(): To display the sorted 
 *
 * @author (Patan Mohammed Riyaan)
 * @version (07-11-24)
 */
public class SortSearch
{
    int arr[];
    int item;
    int N;
    public SortSearch()
    {
        arr = new int[100];
        for(int i = 0; i < 100; i++){
            arr[i] = 0;
        }
        item = 0;
        N = 0;
    }

    public SortSearch(int L)
    {
        if(N < 100)
            N = L;
        else{
            System.out.println("Range < 100");
            System.exit(0);
        }
    }

    void inputData(){
        arr = new int[N];
        System.out.println("Enter the array elements: ");
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < N; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the search element: ");
        item = sc.nextInt();
    }

    void bubbleSort(){
        for(int i = 0; i < N-1; i++){
            for(int j = 0; j < N-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    void binSearch(){
        System.out.println("The search element: " + item);
        int i = 0, j = 0, ub = (N-1), lb = 0, p = 0, k = 0;
        while(lb<=ub){
            p = (lb + ub)/2;
            if(arr[p] == item){
                k = 1;
                break;
            }
            if(arr[p] > item){
                ub = p - 1;
            }
            if(arr[p] < item){
                lb = p + 1;
            }
        }
        if(k == 1){
            System.out.println("The Element was found in the array!" + " Index is: " + (p+1));
        }else{
            System.out.println("Element is not present!");
        }
    }

    void display(){
        for(int i = 0; i < N; i++){
            System.out.print(arr[i] + ( (i == (N-1))? "." : ", ") );
        } 
        System.out.println();
    }

    public static void main(){
        SortSearch ob = new SortSearch();//to call the constructor
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Length of the array: ");
        int L = sc.nextInt();
        SortSearch ob1 = new SortSearch(L);
        ob1.inputData();
        ob1. bubbleSort();
        ob1.binSearch();
        ob1.display();
    }
}
