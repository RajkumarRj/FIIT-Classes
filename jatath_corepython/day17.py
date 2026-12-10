

# polymorphism-> many forms

# method overriding  

# class Payment:
#     def pay(self):
#         print("User payment successfully")

# class UPI(Payment):
#     def pay(self):
#         print("User paid using UPI")


# class COD(Payment):
#     def pay(self):
#         print("User payment will be pay in cash")


# p1 = UPI()

# p1.pay("jagath")

# p2 = COD()

# p2.pay("jagath")


# abstraction

# coffee brewing machine 

from abc import ABC , abstractmethod

class coffeeMachine(ABC):

    @abstractmethod
    def sugar(self):
       pass

    @abstractmethod
    def coffeePowder(self):
        pass

    def greet(self):
        print("Geadfdsfa")
   


class Coffee(coffeeMachine):

    def sugar(self):
        print("Sugar is added")


    def coffeePowder(self):
        print("Coffee powder is added")



c1 = Coffee()
c1.sugar()