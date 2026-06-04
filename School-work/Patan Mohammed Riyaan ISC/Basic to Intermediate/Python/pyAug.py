#Concepts: Sets

mySet = {1, 2, 3, 4, 2, 3, 4, 5}
#Output: {1, 2, 3, 4, 5}
print(mySet)
#In a set, it is unordered + it does not allow duplicate values.

mySet.add(10)
#Output: {1, 2, 3, 4, 5, 6}
print(mySet)

mySet.remove(3)
#Output: {1, 2, 4, 5, 6}
print(mySet)

mySet.clear()
#output: set() => signifying an empty set;
print(mySet)

#2: Union and Intersection
set1 = {1, 2, 3, 4, 5, 6, 7}
set2 = {6, 7, 8, 9}
my_Set = set1.union(set2) # Prints the union of the two sets
print(my_Set)

my_Set1 = set1.intersection(set2)
print(my_Set1) # gives: set() when there are no common eleemnts

#3: Difference
Set1 = {1, 2, 8, 4}
Set2 = {1, 2, 3, 4, 8}
myset = Set1.difference(Set2) # Elements in set1 that are not present in set 2
print(myset)
myset = Set1.symmetric_difference(Set2)#Only A union Only B
print(myset)

#Subset and superset
A = {1, 2, 3, 4}
B = {2, 3, 4}
subset = B.issubset(A)
superset = A.issuperset(B)
print(subset, superset)#True, True

#Type function
A1 = (1, 2, 3, "Riyaan", "Hrishik")
A2 = [1, 2, 4, "Riyaan", 'a']
print(type(A)) # Output: <class 'set'>
print(type(A1)) # Output: <class 'tuple'>
print(type(A2)) # Output: <class 'set'>

