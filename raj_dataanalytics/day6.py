

# string is immutable 

name ="Raj,kumar,fiit,python"

print(  name.split(",") )


courses = ["python", "java", "javascript", "excel"]

print(  "--".join(courses) )


print(  name.isalnum() )

print(  name.isdigit() )

print(  name.isalpha() )

print( name.swapcase()  )


print(  name.strip()  ) # remove space on both end

print(  name.lstrip()  ) # remove space on start 

print(  name.rstrip()  ) # remove space on end 



print(  len(name)  )

# print(name)
# concatenation
print( name + " Welcome")

print( name  *  5)

# in oooperator 
course = "Java programming"

print( "Python" in course  )


print(  name.capitalize() )

print(  name.upper() )

print(  name.lower() )

print(  name.count("a") )

print(  name.index("a") )

print(  name.startswith("raj") )


print(  name.endswith("ar") )

print(  name.replace("r" , "FIIT") )



 


# print( type(name) )