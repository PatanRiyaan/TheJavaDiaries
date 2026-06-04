package BounteousNature.PYQSCODE;


/**
 * Write a description of class Sum here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Sum
{
    int n; Sum right;
    Sum(){
        n = 0;
        right = null;
    }
    int listsum(Sum start){
        Sum ptr = start;
        int sum = 0;
        while(ptr != null){
            sum += (ptr.n % 2 == 0) ? ptr.n : 0;
            ptr = ptr.right;
        }
        return sum;
    }
}