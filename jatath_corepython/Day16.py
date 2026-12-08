# oop => object oriented programming 

# inheritance 

# class Parent:

#     salary = 80000

#     def displaySalary(self):
#         print(f"my salary is {self.salary}")



# class Jagath(Parent) :
    
#     def greet(self):
#         print("CHild class jagath")


# child = Jagath()


# child.greet()
# child.salary = 20000
# print(child.salary)

# child.displaySalary()


# Encapsulation 
# bind attribute with method together

# name mangling 

class Bank:

    def __init__(self):
        self.__accountNumber = "123456789"


    def displayaccount(self):
        print(self.__accountNumber)
        

    def setAccount(self, accountNumber):
        self.__accountNumber = accountNumber



bank = Bank()

# print(bank.__accountNumber)
bank.setAccount("567")
bank.displayaccount()

