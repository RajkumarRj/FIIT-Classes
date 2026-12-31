# import calculator
# import math
# import os 
# import datetime
# import statistics


# data = [80, 80,80,90,90,100]

# print( statistics.mean(data) )

# print( statistics.median(data) )

# print( statistics.mode(data) )



# # FIIT -> Futura Innovative Information Technology


# now = datetime.datetime.now()

# print(now)

# print(now.year , now.month, now.day, now.minute*(1/10), 
#       now.hour, now.second, now.microsecond)


# print( datetime.date.today()  )

# print(  datetime.timedelta(days=10) )


# birth = datetime.datetime.strptime("06-10-2007", "%d-%m-%Y" )
# today = datetime.datetime.strptime("31-12-2026", "%d-%m-%Y" )


# diff = today - birth 

# print( diff.days)




# print(  os.getcwd() )

# print(  os.cpu_count() )

# # print(  os.mkdir("jagath") )


# # print(  os.listdir("E:/Fiiit") )


# # print(  os.rename("day19.py", "19day.py") )

# # print(  os.remove("students.txt") )











# print(  math.floor(4.5) )

# print(  math.ceil(4.5) )

# print(  math.sqrt(64) )


# print(  math.factorial(5) )

# print(  abs(math.cos(3)) )

# print(  math.pow(2,3) )






# # built-in , user-defined modules 


# result = calculator.add(100,20)

# print(result)

# age = 28

# result = "Eligible" if age>=18 else "not eligible"


# print(result)


def countdown(n):

    if n==0:
        print("Done")
        return 

    countdown(n-1)
    print(n)



countdown(5)