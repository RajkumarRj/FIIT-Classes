# loops ->


# for , while 
# indentation 
# 1 tab -> 4 space 
# find even number between 1 to 25 

for i in range(1,26):

    if i % 2 != 0:
        print("odd numbers", i)



# arrays => list

marks = [90,70,59,89,45,78]

findElement = 989

for i in range(6):

    if marks[i] == findElement:
        print("element found")
    else:
        print("not found")


class Student:

    def __init__(self, name):
        self.name = name
        print("Welcome ", self.name)


s1 = Student("Anbu")

s2 = Student("Santhosh")

# n8n