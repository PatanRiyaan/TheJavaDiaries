package BounteousNature.PYQSCODE;
import java.util.*;
/**
Question 8 [10]
A class Flipgram has been defined to flip the letters of the left and right halves of a nonheterogram word. If the word has odd number of characters, then the middle letter remains
at its own position.
A heterogram is a word where no letter appears more than once.
Example 1: INPUT : BETTER
OUTPUT: TERBET
Example 2: INPUT : NEVER
OUTPUT: ERVNE
Example 3: INPUT : THAN
OUTPUT: HETEROGRAM
The details of the members of the class are given below:
Class name : Flipgram
Data member/instance variable:
Suggestions for teachers
? Provide more exercises to students on
how objects are passed to functions via
parameters.
? Explain the concepts of onedimensional and two-dimensional
arrays with multiple practical examples.
? Emphasis should be laid on array
declaration, memory allocation,
iteration, and manipulation.
? Clearly explain the difference between
pass by value and pass by reference,
using diagrams and traceable examples
to demonstrate how data is transferred
and modified in each case.
? Instruct students to read the question
and respond strictly according to the
given rubric.
? Elucidate the concept of dynamic
binding (runtime polymorphism) with
suitable examples involving method
overriding and late binding.
? Explain the usage of the dot (.) operator
for accessing members and methods
and demonstrate it through examples.
? Highlight the purpose and usage of flag
variables to help students manage
control flow, especially in conditional
checks and loop-based logic.
2025 ISC- Computer Science 25
word : to store a word
Methods/Member functions:
Flipgram(String s) : parameterised constructor to assign word = s
boolean ishetero( ) : to return true if word is a heterogram else
return false
String flip( ) : to interchange the left and right sides of a
non-heterogram word and return the
resultant word
void display( ) : to print the flipped word for a nonheterogram word by invoking the method
flip( ).An appropriate message should be
printed for a heterogram word
Specify the class Flipgram giving the details of the constructor(String), boolean ishetero(
), String flip( ) and void display( ). Define a main( )function to create an object and call the
functions accordingly to enable the task. 
 */
public class Flipgram
{
    String word;
    Flipgram(String s){
        word = s;
    }
    boolean ishetero(){
        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            if(word.indexOf(ch) != word.lastIndexOf(ch))
                return false;
        }
        return true;
    }
    String flip(){
        if(word.length()%2 != 0){
            int l = (word.length()-1)/2;
            String l1 = word.substring(0, l);
            String l2 = word.substring(l+1);
            return (l2 + word.charAt(l) + l1);
        }
        else{
            int l = word.length()/2;
            String l1 = word.substring(0, l);
            String l2 = word.substring(l);
            return (l2 + l1);
        }
    }
    void display(){
        if(ishetero())
            System.out.println("HETEROGRAM");
        else{
            System.out.println(flip());
        }
    }
}