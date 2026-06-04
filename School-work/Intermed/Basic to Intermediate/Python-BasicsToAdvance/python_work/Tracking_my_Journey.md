08-12-2024
# I started learning python!
- I created my first python file, hellow_world.py
- It’s best to use lowercase letters and underscores for spaces in file and folder names, because Python uses these naming conventions.
- The extension .py tells Sublime Text that the code in your file is written in Python, which tells it how to run the program and highlight the text in a helpful way

- Python displays a trace back, which is an error report
- syntax is very important in programming

- The command dir, for directory, shows you all the files that exist in the current directory

# Now some Varibales and Simple Data types
- Python interpreter, which reads through the program and determines what
each word in the program means.
- As you write your programs, your editor highlights different parts of your program in different ways. 

- For example, it recognizes that is print()
the name of a function and displays that word in one color. It recognizes that is not Python code and displays that phrase in a
"Hello Python world!" different color.
 This feature is called "syntax highlighting" and is quite useful as you start to write your own programs.

## Variables:
- Every variable is connected to a value, which is the information associated with that variable.
- You can change the value of a variable in your program at any time, and Python will always keep track of its current value.

    ### Naming a Variable: 
    - Variable names can contain only letters, numbers, and underscores. They can start with a letter or an underscore, but not with a number. For instance, * you can call a variable message_1 but not 1_message. *
    - Spaces are not allowed in variable names
    - underscores can be used to separate words in variable names e.g., greeting message will cause errors.
    - Avoid using Python keywords and function names as variable names; that is, do not use words that Python has reserved for a particular programmatic purpose, such as the word print.
* use page 471 for Python Keywords.
    - Variable names should be short but descriptive. For example, name is better than n, student_name is better than s_n, and name_length is better than length_of_persons_name.
    - Be careful when using the lowercase letter l and the uppercase letter O because they could be confused with the numbers 1 and 0.

** The Python variables you’re using at this point should be lowercase. You won’t get errors if you use uppercase letters, but uppercase letters in variable names have special meanings that we’ll discuss in later chapters.
### What is traceback?
A traceback is a record of where the interpreter ran into trouble when trying to execute your code.
* A name error usually means we either forgot to set a variable’s value before using it, or we made a spelling mistake when entering the variable’s name.
    ### Variable as labels

## Data Types:
1. string
- A string is a series of characters. Anything inside quotes is considered a string in Python, and you can use single or double quotes around your strings. 