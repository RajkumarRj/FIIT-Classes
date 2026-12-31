# # print("Start")


# # # try except else finally 

# # try:
# #     n = int(input())
# #     # print(10/0)

# # except (ZeroDivisionError , ValueError):
# #     print("Error occured")

# # else:
# #     print(n)
# # finally:
# #     print("Thank you using ATM")

# # print("End")


# # age = 15

# # # custom exception 
# # class AgeNotSatisfied(Exception):
# #    pass



# # if age < 18:
# #     raise AgeNotSatisfied("Error occured age is less than ")

import random

for i in range(5):
    print(random.randint(5,10))
    print(random.random() * 10 )


colors = ["red", "blue", "green", "black"]


print(random.choice(colors))

cards = [1,2,3,4,5]
random.shuffle(cards)
print(cards)


otp = random.randint(100000,999999)
print("OTP:",otp)


# import sqlite3

# connection = sqlite3.connect("example.db")

# cursor = connection.cursor()


# cursor.execute(""" 
#     CREATE TABLE IF NOT EXISTS students(
#         id INTEGER PRIMARY KEY  ,
#         name TEXT,
#         course TEXT
#     )
#   """)


# cursor.execute("""

#     INSERT INTO students(id, name, course) VALUES(1,"JAGATH","PYTHON")
    
# """)

# connection.commit()


# cursor.execute("""
#     SELECT * FROM students
# """)

# rows = cursor.fetchall()

# for row in rows:
#     print(row)