package Recursion;
import java.util.*;
public class SelecSortRec
{
    int arr[] ={10, 5, 9, 8, 6, 7, 4, 3, 1, 2, 0};
    int minVal(){
        int min = 0, t = 0;
        for(int i = 0; i < arr.length-1; i++){
            min = i;
            for(int j = i+1; j < arr.length; j++){
                if(arr[min] > arr[j])
                    min = j;
            }
            t = arr[min];
            arr[min] = arr[i];
            arr[i] = t;
        }
        return min;
    }

    int minPos(int min, int i){
        for(int j = i+1; j < arr.length; j++){
            if(arr[min] > arr[j]) min = j;
        }
        return min;
    }

    /*
     * j = i+1;
    if(j < arr.length){
    if(arr[min] > arr[j]){
    return selecsort(t, j, i, j++);
    }
    }
     */

    void selecsort(int i){
        if (i >= arr.length - 1)
            return;
        int min = minPos(i, i);
        // Swap the elements
        int t = arr[min];
        arr[min] = arr[i];
        arr[i] = t;
        // Recursive call for next index
        selecsort(i + 1);
    }
    void display(){
        for(int i = 0; i < arr.length; i++) System.out.print(arr[i] + " ");
    }
}
