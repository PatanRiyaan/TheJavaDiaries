#Dictionary in Python (key: value)
from ast import While
from math import floor, ceil


mydi = {"Germany" : "Berlin", "Italy" : "Rome", "England" : "London"}
words = {1: "One", 2: "Two", 3: "Three", 4: "Four", 5: "Five", 6: "Six", 7:"Seven", 8: "Eight", 9: "Nine", 10: "Ten", 11: "Eleven", 12: "Twelve", 13: "Thirteen", 14: "Forteen", 15: "Fifteen", 16: "Sixteen", 17: "Seventeen", 18: "Eighteen", 19: "Nineteen", 20: "Twenty", 30: "Thirty", 40: "Forty", 50: "Fifty", 60: "Sixty", 70: "Seventy", 80: "Eighty", 90: "Ninty", 100: "Hundred"}

mydi["Italy"] = "Vatican"#changes the value of the key
mydi["Italy"] = "Rome"
print(mydi, "\n------------")
print(words, "\n------------")

a = input("Enter a key: ", )
print("The capital is: ", mydi[a])
b = (int)(input("Enter a number: ", ))
print(words[b])

#Define a function:
def emi_calculator(p,r,t):
    r = r/(12 * 100)
    t = t * 12
    emi = ((p * r * pow(1 + r, t))/ (pow(1 + r, t) - 1))
    return emi

emi = floor(emi_calculator(10000, 10, 2))
print("Monthly EMI is: ", emi)
emi = ceil(emi_calculator(10000, 10, 2))
print("Monthly EMI is: ", emi)

    

num = (int)(input("Enter a number: ", ))
rev = 0
if(num > 20 & num < 100):
    c = num % 10
    d = (int)(num /10) * 10
    print(words[d], " ", words[c])
    
else: 
    print(words[num])