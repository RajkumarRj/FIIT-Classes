# nested 

# def outer():
#     message = "Outer function"
#     def inner():
#         nonlocal message
#         message = "inner function"
#         print(message)

#     inner()
#     print(message)


# outer()

# lambda function 

# def square(x):
#     return x*x


# print(square(5))


# lambda arguments : expression 
square = lambda x,y : x*y


print(square(5,10))
print(square(5,10))
print(square(5,10))


# map, filter, reduce 


numbers = (1,2,3,4,5,6,7,8,9,10)


outputNumbers = list(map(lambda x : x *2, numbers))

print(outputNumbers)



filteredValues = tuple(filter(lambda x : x % 2 == 0 , numbers))


print(filteredValues)


from functools import reduce


# reduce 

sales = [10000, 5000,3000, 1000, 2000,1500]


total = reduce(lambda a,b : a+b , sales)

print(total)


products = ["Laptop", "phone", "Earphone", "Headset", "Earbuds", "Smartwatch"]


combined = list(zip(products, sales))


print(combined)


print(list(zip(products, sales)))