# control structures -> decision making statement, loops 


# decision making statement 

# if , if else, elif , nested if, match 

# 1tab = 4 space 

# age = 18

# if age >= 21 :
#     print("You are major")
# else:
#     print("you are not major")


marks = 60

# 80 >= 90

if marks >= 90:
    a = 10+10

elif marks >=80:
    print("B grade")
    
elif marks >= 70:
    print("C grade")
else:
    print("Fail")



age = 9
voterId = True

if age >= 18:
    if voterId:
        print("You are eligible to vote")
    else:
        print("you don't have voter id ")
else:
    print("you age is less than 18 ")




course = "DSA"


match(course):
    case "Data analyst":
        print("Student taken data analyst course")

    case "Data Science":
        print("Student taken data science")

    case "Full stack":
        print("Student taken full stack")

    case _:
        print("Not course available")




# loops -> repetitive statement

# for, while 

# 50 to 100 

for r in range(1, 26):

    if r % 2 == 0:
        print(r)



j = 1

while( j <= 5 ):
    print(j)
    j += 1