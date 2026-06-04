# When you’re writing long numbers, you can group digits using underscores to make large numbers more readable

universe_age = 14_966_901_000
# But! When you print a number that was defined using underscores, Python prints only the digits

## Concept:
# Python ignores the underscores when storing these kinds of values. Even if you don’t group the digits in threes, the value will still be unaffected. 
# To Python, 1000 is the same as 1_000, which is the same as 10_00. This feature works for integers and floats.

# ------

## Concept 02: Mutlitple Assignments
# You can assign values to more than one variable using just a single line. This can help shorten your programs and make them easier to read; you’ll use this technique most often when initializing a set of numbers
x, y, z = 0, 0, 10
first_name, last_name = "Patan Mohammed", "Riyaan"
print(x, y, z, first_name, last_name)

## Note: You need to separate the variable names with commas, and do the same with the values, and Python will assign each value to its respectively positioned variable. As long as the number of values matches the number of variables, Python will match them up correctly.

# --------

## Constants
# -> A constant is like a variable whose value stays the same throughout the life of a program

# Python does not have built-in constant types

# Definatioon of constants in Python: 
# -> Python programmers use ALL CAPITAL LETTERS to indicate a varibale should be TREATED as a CONSTANT and NEVER BE CHANGED:
MAX_CONNECTIONS = 5000
# let me try and change it:
MAX_CONNECTIONS = 6000
# So a program uses Capital to just tell the people reading that u should not change!
print(MAX_CONNECTIONS)

