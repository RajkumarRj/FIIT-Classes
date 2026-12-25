# # file handling 

# # GUI -> Graphical User Interface


# file = open("students.txt", "r")

# # file.write("Jagath is student")



# print(  file.read()  )

# file.close()

# exceptional handling 

# try, except, else, finally 
try:
    arr = [1,23]
    print(arr[10])
    print(10/0)

except ZeroDivisionError as e:
    print("error occured", e)
except IndexError as e:
    print("Error occured", e)
finally:
    print("overed")



with open("students.txt", "w") as file:

    for i in range(3):
        file.write("Hello\n")


with open("students.txt", "r") as file:
    print(file.read())
