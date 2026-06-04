# Generate this data:
#data = [{"name":"alice smith", "age" : "30", "email": "alice@example.com", "salary" : "50000.00", "join_date":"2022-03-15"},
# {"name":"bob gray", "age" : "17", "email": "bob@not-an-email", "salary" : "60000.00", "join_date":"invalid date"}, {"name":"charlie brown", "age" : "None", "email": "charlie@example.com", "salary" : "-1500.00", "join_date":"2021-07-01"}]

#Question 1: Capitaise the string - data = [{**d, "name" d["name"].title()} for d in data]
#Validate the numeric age: 18 to 60 is the range for validation.
#Validate the email
#Validate the missing values
#Handle the missing values
#Standardise the date format(DD-MM-YY)

from turtle import title


data = [{"name":"alice smith", "age" : "30", "email": "alice@example.com", "salary" : 50000.00, "join_date":"2022-03-15"},
{"name":"bob gray", "age" : "17", "email": "bob@not-an-email", "salary" : 60000.00, "join_date":"invalid date"}, {"name":"charlie brown", "age" : None, "email": "charlie@example.com", "salary" : -1500.00, "join_date":"2021-07-01"}, {"name":"Harry brown", "age" : None, "email": "charlie@example.com", "salary" : None, "join_date":"2021-07-01"}]
print("Changing the name to Toggle Case", )
data = [{**d, "name": d["name"].title()} for d in  data]
#.title() - so it changes the string to toggle case first letter is capitalised
#.upper() - all to upper case
#.lower() - all to lower case
print(data)

print("Done with that, now movid to validate the age", )
data = [{**d, "age" : d["age"] if isinstance(d["age"], int) and 18 <= d["age"]<= 60 else 25} for d in data]
#isinstance() - conerts string to int.
print(data)

print("Done with that, now moving to validate the salary", )
data = [{**d, "salary" : d["salary"] if d["salary"] is not None else 30000} for d in data]
data = [{**d, "salary" : max(d["salary"], 0 )} for d in data]
print(data)

print("Done with that, now moving to validate the salary", )
data = [{**d, "salary" : d["salary"] if d["salary"] is not None else 30000} for d in data]
data = [{**d, "salary" : max(d["salary"], 0 )} for d in data]
print(data)

print("Done with that, now moving to validate the email", )
#data = [{**d, "email" : d["email"] if d["email"].ends("@gmail.com") else d["email"].remove().add("@gmail.com")} for d in data]
print(data)
