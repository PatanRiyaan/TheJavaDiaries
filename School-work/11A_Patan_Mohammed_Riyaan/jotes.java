
/*


 
 * 3. Bouncy Number:
 * if the digits of the numbers are unsorted, e.g., 22344 (not a bouncy number, ascending), 7410 (not a bouncy number, descendiing)
 * Note: number should be greater than hundred
 * Write a program to accept a number to check whether it is bouncy number or not and display
 * 
 * 4. Smith Number: A smith number is a composite number whose sum of the digits equals the sum of its PRIME factors
 * e.g., 85, Sum of digits: 8 + 5 = 13, factors: 5, 17 => Sum of each digit of the factors: 5 + 1 + 7 = 13
 --------------------------------------------------------------------
 * Class exchange accepts a sentence and interchanged he first and last alphabet for each
 * word of the sentence except for single letter words
 * teh words are seperted by a single space and terminated by a fullstop
 * 
 * classname: Exchange
 * -Datamembers-
 * sent:store the sentence
 * rev:store new sentence after interchanging
 * size:length of the sentence
 * -Member functions-
 * Exchange():initialize datamembers 
 * void readsentence():accept sentence
 * void exchange():interchange
 * void display():display sentence
 * 
 * ----------------------------------------------------------------------
 * Odious is a positive whole number which has an odd number of ones in its binary 
 * equivalent eg: 7 ->111; 3 ones hence 7 is Odious
 * 
 * class name:Odious
 * -Data members-
 * num[]:int array to store elements of max size 150
 * n: actual size of the array 
 * -member functions-
 * Odious():store 0 in each array location 
 * Odious(int nx):assign the argument nx to n as size of array  
 * void inputArray():enter n integer elements into array num 
 * void printodious():to read the numbers one by one from array num
 *                    and print only odious numbers
   
 * --------------------------------------------------------------------                   
 *define a class Coding to perform string related operations on
 *a word containing alphabets only; ascii value for each is considered
 *lowest and highest ascii value is displayed
 *-Datamembers-
 *wrd:store the word
 *len:store length of word
 *-member functions-
 *Coding():initialise data members 
 *void accept(): accept a word
 *void find(): display all characters of wrd along with ascii codes, 
 *also display highest and lowest ascii code 
 *void show() to display the original word
 *                    
 * 
   */


 * Accept a word in Uppercase and check for the position for the first occurence of a vowel
 * and preform the following operations:
 * (i) Wordsd which begin with a vowel are concatinated with "Y"
 * e.g, EUROPE, EUROPEY
 * (ii)Words that contain a vowel in between should have the first part from the positon of the vowels
 * till the end, followed by the part of the string from beginning till position of the vowel and is
 * concatinated with "C". ForexAMPLE: PROJECT => OJECTPRC
 * (iii) word that DO NOT contain a vowel are concatinated with N. e.g., SKY => SKYN
 * 
 * Define a class Rearrange using the descritpions of the data memebers and memeber functions
 * Class Name: Rearrange
 * Data Members/Instance Variables:
 * Txt: string to store a word.
 * Cxt: string to store the rearranged word
 * len: Integer to store length of the word.
 * Memeber Functions/ Methods:
 * Rearrange(): A default constructor to initialise the instance varibales
 * void readword(): to accept the word in Txt in Upper Case
 * void convert(): converts the word into its changed form accd, to the rules i, ii, iii
 * and stores it in string Cxt.
 * void display(): to print original and the changed word.'
 * 
 * Specify the class Rearrange() giving the details of the constructor, functions void readword(), void
 * convert(), and void display(). Write a main() function to create an object and call the functions
 * [ISC: 2010]
