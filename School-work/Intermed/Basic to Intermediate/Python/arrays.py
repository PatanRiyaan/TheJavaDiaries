mylist = [1, 2, 3, 4, "apple", "banana"]
print(mylist)
myList = [12, 45, 2, 41, 31, 10, 8, 6, 4]
myList.sort()
print("The smallest element:", myList[0])
print("The second smallest element:", myList[1])
print("The largest element:", myList[len(myList)-1])
print("The second larget element:", myList[len(myList)-2])

#using a function
tuple1 = (23, 43, 56, 78, 1, 3, 4, 5)

# sort(), sorted()
print("The smallest element:", tuple1[0])
print("The second smallest element:", tuple1[1])
print("The largest element:", tuple1[len(tuple1)-1])
print("The second larget element:", tuple1[len(tuple1)-2])

lis = [("Lucky", 0.265), ("Nikhil", 100.625), ("Anand", 12.0), ("Hrishik", 10000.00), ("Victor", 10000000000.00)]

def arrange(lis):
    lis.sort(key = lambda x: x[1], reverse = True)
    print(lis)
#can sort based on index of each index of the tuple! Can use this function for 
arrange(lis)