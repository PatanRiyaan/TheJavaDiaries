# 1. CHange Case in a String using Methods

## A. title()
name = "patan mohammed riyaan"
print(name.title())
# In the above example, the variable 'name' refers to the lower case string.
# The method title() appears after the varibake in the print() call.
# What is a method? 
# Answer: A method is an action that Python can perform on a piece of data
# The dot (.) after name in name.title() tells Python to make the method title() act on the variable name.
# Every method has is followed by a set of parentheses, because the methods often nees additional information to do this work.


## The Use of title() method:
# -changes each word to title case, each word begins with a capital letter.
# so, PATAN, Patan, patan displays 'Patan'.
# -----


## .upper(), .lower()
print(name.upper())
print(name.lower())
# Use of lower() method: particularly useful for storing data


## B. Using Variables in Strings
first_name = "patan"
middle_name = "mohammed"
last_name = "riyaan"
full_name = f"{first_name} {middle_name} {last_name}"
# To insert a variable’s value into a string, place the letter f immediately before the opening quotation mark
# Put braces around the name or names of any variable you want to use inside the string. Python will replace each variable with its value when the string is displayed.

## Concept: f-strings:
# -> the 'f' in the above example is for 'format', because Python formats the strings by replacing the name of any varibale in braces with its value.

#Let's greet ourselve:
message = f"Hello, {full_name.title()}!"
print(message)

## Note: If you’re using Python 3.5 or earlier, you’ll need to use the format() method rather than this f syntax. To use format(), list the variables you want to use in the string inside the parentheses following format.
# Each variable is referred to by a set of braces; the braces will be filled by the values listed in parentheses in the order provided:
full_name = "{} {} {}".format(first_name, middle_name, last_name)
print(full_name.title())


# C. Adding Whitespaces to String with Tabs or New Lines
## Concept: In programming, whitespace refers to any nonprinting character, such as spaces, tabs, and end-of-line symbols.
print("\tPython") # adds a tab, while printing
print("Languages:\nPython\nC\nJavaScript\nJava") # adds a new line to the output
print("Languages:\n\tPython\n\tC\n\tJavaScript\n\tJava") # we can use \n and \t anytime in the string.
## Concept: The string "\n\t" tells Python to move to a new line, and start the next line with a tab

## D. Stripping Whitespace: rstrip()
# It’s important to think about whitespace, because often you’ll want to compare two strings to determine whether they are the same
# For example, one important instance might involve checking people’s usernames when they log in to a website.

### Concept: Python can look for extra whitespace on the right and left sides of a string. To ensure that no whitespace exists at the right end of a string, use the rstrip() method.

favourite_language = ' python '
print(favourite_language)
print("After stripping: ", favourite_language.rstrip() + "*")
## Note: When the rstrip() method acts on the variable favorite_language at, this extra space is removed. However, it is only removed temporarily. If you ask for the value of favorite_language again, you can see that the string looks the same as when it was entered, including the extra whitespace
print(favourite_language + "*")
## To remove the whitespace from the string permanently, you have to associate the stripped value with the variable name

# 1. there are three types of striping methods: 
# a. rstrip(): strips the whitespace from right side
# b. lstrip() : strips the whitespace from left side
# c. strip() : strips the whitespace from both sides

# Next apostrophe.py