package patan;

import java.util.*;
/*
 * Write a description of class Numbers here.
 * As per the number theory there are many types of special numbers. Some of these special number types are given below:
 * Armstrong / narcisscit  Number: An armstrong number aka, ----- number is the one, whose individual digits' cube sum is equal to the number itself.
 * e.g., 407 is an armstrong number becasue 407 = 64 + 0 + 343
 * Armstrong Like numbers: An armstrong number is a 3 digit number that is equal to the sum of the cubes of all its digits. 
 * There are numbers that are armstrong like e.g., the numbers that are equla to the sums of cubes of its third part
 * 165033: 16*16*16 + 50*50*50 + 33*33*33
 * Similarly a 9-digit number 166500333: 166*166*166 + 500*500*500 + 333*333*333
 * 
 * Write a class called Numbers with the following instructions
 * Class Name: Numbers
 * Data Memebers / Instance Variables: 
 * number : long type
 * 
 * Memeber Methods / Functions:
 * boolean isArmstrong(): checks for the armstrong number
 * boolean isArmstrongLike(): checks for armstrong like numbers
 * void genArmstrongNos() : Generates armstrong numbers
 * void genArmstrongLikeNos(): Generates 6-digit armstrong number
 */
public class Numbers {
    static long number = 0;

    // Check if the number is Armstrong
    boolean isArmstrong(long num) {
        long sum = 0, d = 0;
        long original = num;
        while (num != 0) {
            d = num % 10;
            sum += d * d * d;
            num /= 10;
        }
        return sum == original;
    }

    // Check if the number is Armstrong-like
    boolean isArmstrongLike(long num) {
        int divisor;
        long sum = 0;
        long original = num;
        int digits = 0;
        while (num != 0) {
            digits++;
            num /= 10;
        }
        num = original;

        if (digits % 3 == 0) {
            divisor = (int) Math.pow(10, digits / 3);
            while (num != 0) {
                long part = num % divisor;
                sum += part * part * part;
                num /= divisor;
            }
        }
        return sum == original;
    }

    // Generate Armstrong numbers up to the 'number'
    void genArmstrongNos() {
        for (long i = 1; i <= number; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Generate Armstrong-like numbers for 6-digit numbers
    void genArmstrongLikeNos() {
        for (long i = 100000; i <= 999999; i++) {
            if (isArmstrongLike(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Main method to execute the program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Numbers ob = new Numbers();
        System.out.println("Enter a number: ");
        number = sc.nextLong();
        ob.genArmstrongNos();
        ob.genArmstrongLikeNos();
    }
}
