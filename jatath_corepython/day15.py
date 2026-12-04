


class Student:

    # parameterized constructor 
    def __init__(self, name, age, school):
        self.name = name
        self.age = age 
        self.school = school
        print("Constructor called")
        





s1 = Student("Jagath" , 19, "Spark")

print(s1.name, s1.age, s1.school)


s2 = Student("Siddharth", 20, "Spark")

print(s2.name, s2.age, s2.school)












# class Student:
#     name = "Jagath"
#     rollNo = 1
#     school = "Spark"

#     def displayDetails(self):
#         self.name = "Data"
#         print(self.name, self.rollNo, self.school)



# s1 = Student()
# s1.name = "fiit"

# s1.displayDetails()

# print(s1.name)

# # second object 

# s2 = Student()


# print(s2.name)



