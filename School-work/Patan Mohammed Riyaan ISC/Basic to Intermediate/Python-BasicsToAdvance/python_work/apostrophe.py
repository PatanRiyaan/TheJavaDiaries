# A 'syntax error' occurs when Python doesn’t recognize a section of your program as valid Python code.

#This happens because Python interprets everything between the first single quote and the apostrophe as a string.

message = "One of python's strengths is its diverse community."
print(message)
# Concpet: if u use 'One of ... python's .... community ' then it shows a error, i.e., it cannot identify where the srting ends.
# Error it shows: 
#  File "apostrophe.py", line 1  
# message = 'One of Python's strengths is its diverse community.' 
# SyntaxError: invalid syntax 

name = "Eric"
message = "Hello " f"{name}, would you like to learn some Python Today?"
print(message)

name = "Patan Mohammed Riyaan"
print(name.title())
print(name.lower())
print(name.upper())

famous_person = "Albert Einstein"
message = f'{famous_person} once said, "A person who never made a mstka never tried anything new."'
print(message)

name = "\t Patan Mohammed Riyaan \t"
print(name)
name.lstrip()
name.rstrip()
print(name)

## next integers.py